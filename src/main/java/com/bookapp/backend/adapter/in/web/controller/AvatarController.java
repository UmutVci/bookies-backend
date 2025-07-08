package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.request.book.BookUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.AvatarWebMapper;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.ports.in.IAvatarService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/avatar")
public class AvatarController {

    private final IAvatarService avatarService;
    private final AvatarWebMapper mapper;

    @GetMapping("/{userId}")
    @Operation(summary = "Get a avatar by user id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Avatar found"),
            @ApiResponse(responseCode = "404", description = "Avatar couldnt found")
    })
    public ResponseEntity<AvatarResponseDto> getAvatarById(@PathVariable Long userId) {
        Avatar avatar = avatarService.getById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Avatar with id " + userId + " not found"));
        AvatarResponseDto dto = mapper.toResponseDto(avatar);
        dto.add(linkTo(methodOn(AvatarController.class).getAvatarById(userId)).withSelfRel());
        dto.add(linkTo(methodOn(AvatarController.class).updateBook(avatar.getId(), null)).withRel("update"));
        return ResponseEntity.ok(dto);
    }
    @Operation(summary = "Update an existing book by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Avatar updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Avatar not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AvatarResponseDto> updateBook(@PathVariable Long id,
                                                      @Valid @RequestBody AvatarUpdateDto requestDTO) {
        Avatar updatedAvatar = mapper.toDomain(requestDTO);
        updatedAvatar.setId(id);
        Avatar result = avatarService.update(id, updatedAvatar);
        AvatarResponseDto dto = mapper.toResponseDto(result);

        dto.add(linkTo(methodOn(AvatarController.class).getAvatarById(id)).withSelfRel());
        dto.add(linkTo(methodOn(AvatarController.class).updateBook(id, null)).withRel("update"));

        return ResponseEntity.ok(dto);
    }
}
