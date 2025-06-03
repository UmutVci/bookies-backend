package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.list.ListCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.list.ListUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.list.ListResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.ListWebMapper;
import com.bookapp.backend.domain.ports.in.IListService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(value = "/api/lists", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class ListController {

    private final IListService listService;
    private final ListWebMapper listWebMapper;

    @GetMapping
    public ResponseEntity<List<ListResponseDTO>> getAllLists() {
        List<com.bookapp.backend.domain.model.list.List> lists = listService.getAll();

        List<ListResponseDTO> responseList = lists.stream()
                .map(listWebMapper::toResponseDto)
                .peek(dto -> {
                    dto.add(linkTo(methodOn(ListController.class).getListById(dto.getId())).withSelfRel());
                    dto.add(linkTo(methodOn(ListController.class).updateList(dto.getId(), null)).withRel("update"));
                    dto.add(linkTo(methodOn(ListController.class).deleteList(dto.getId())).withRel("delete"));
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListResponseDTO> getListById(@PathVariable Long id) {
        com.bookapp.backend.domain.model.list.List list = listService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("List with id " + id + " not found"));

        ListResponseDTO dto = listWebMapper.toResponseDto(list);
        dto.add(linkTo(methodOn(ListController.class).getListById(id)).withSelfRel());
        dto.add(linkTo(methodOn(ListController.class).updateList(id, null)).withRel("update"));
        dto.add(linkTo(methodOn(ListController.class).deleteList(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ListResponseDTO> createList(@Valid @RequestBody ListCreateRequestDTO requestDTO) {
        com.bookapp.backend.domain.model.list.List newList = listWebMapper.toDomain(requestDTO);
        com.bookapp.backend.domain.model.list.List saved = listService.create(newList);

        ListResponseDTO dto = listWebMapper.toResponseDto(saved);
        dto.add(linkTo(methodOn(ListController.class).getListById(saved.getId())).withSelfRel());
        dto.add(linkTo(methodOn(ListController.class).updateList(saved.getId(), null)).withRel("update"));
        dto.add(linkTo(methodOn(ListController.class).deleteList(saved.getId())).withRel("delete"));

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ListResponseDTO> updateList(@PathVariable Long id,
                                                      @Valid @RequestBody ListUpdateRequestDTO requestDTO) {
        com.bookapp.backend.domain.model.list.List updated = listService.getById(id)
                .map(existing -> {
                    existing.rename(requestDTO.getName());
                    return listService.update(id, existing);
                })
                .orElseThrow(() -> new EntityNotFoundException("List with id " + id + " not found"));

        ListResponseDTO dto = listWebMapper.toResponseDto(updated);
        dto.add(linkTo(methodOn(ListController.class).getListById(id)).withSelfRel());
        dto.add(linkTo(methodOn(ListController.class).deleteList(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteList(@PathVariable Long id) {
        listService.getById(id)
                .ifPresentOrElse(
                        list -> listService.delete(id),
                        () -> {
                            throw new EntityNotFoundException("List with id " + id + " not found");
                        }
                );

        return ResponseEntity.noContent().build();
    }
}
