package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.author.AuthorResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.AuthorWebMapper;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.in.IAuthorService;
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
@RequestMapping(value = "/api/authors", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class AuthorController {

    private final IAuthorService authorService;
    private final AuthorWebMapper authorWebMapper;

    @GetMapping
    public ResponseEntity<List<AuthorResponseDTO>> getAllAuthors() {
        List<Author> authors = authorService.getAll();
        List<AuthorResponseDTO> responseList = authors.stream()
                .map(authorWebMapper::toResponseDto)
                .peek(dto -> {
                    dto.add(linkTo(methodOn(AuthorController.class).getAuthorById(dto.getId())).withSelfRel());
                    dto.add(linkTo(methodOn(AuthorController.class).updateAuthor(dto.getId(), null)).withRel("update"));
                    dto.add(linkTo(methodOn(AuthorController.class).deleteAuthor(dto.getId())).withRel("delete"));
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> getAuthorById(@PathVariable Long id) {
        Author author = authorService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author with id " + id + " not found"));

        AuthorResponseDTO dto = authorWebMapper.toResponseDto(author);
        dto.add(linkTo(methodOn(AuthorController.class).getAuthorById(id)).withSelfRel());
        dto.add(linkTo(methodOn(AuthorController.class).updateAuthor(id, null)).withRel("update"));
        dto.add(linkTo(methodOn(AuthorController.class).deleteAuthor(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<AuthorResponseDTO> createAuthor(@Valid @RequestBody AuthorCreateRequestDTO requestDTO) {
        Author createdAuthor = authorService.create(authorWebMapper.toDomain(requestDTO));
        AuthorResponseDTO dto = authorWebMapper.toResponseDto(createdAuthor);

        dto.add(linkTo(methodOn(AuthorController.class).getAuthorById(createdAuthor.getId())).withSelfRel());
        dto.add(linkTo(methodOn(AuthorController.class).updateAuthor(createdAuthor.getId(), null)).withRel("update"));
        dto.add(linkTo(methodOn(AuthorController.class).deleteAuthor(createdAuthor.getId())).withRel("delete"));

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> updateAuthor(@PathVariable Long id,
                                                          @Valid @RequestBody AuthorUpdateRequestDTO requestDTO) {
        Author updatedAuthor = authorWebMapper.toDomain(requestDTO);
        updatedAuthor.setId(id); // sadece burada id atanır kontrol etsek tatlı olur sonrasında
        Author result = authorService.update(id, updatedAuthor);
        AuthorResponseDTO dto = authorWebMapper.toResponseDto(result);

        dto.add(linkTo(methodOn(AuthorController.class).getAuthorById(id)).withSelfRel());
        dto.add(linkTo(methodOn(AuthorController.class).deleteAuthor(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable Long id) {
        authorService.getById(id).ifPresentOrElse(
                value -> authorService.delete(id),
                () -> {
                    throw new EntityNotFoundException("Author with id " + id + " not found");
                }
        );
        return ResponseEntity.noContent().build();
    }
}
