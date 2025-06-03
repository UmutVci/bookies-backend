package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.follow.LikedBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.LikedBookResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.LikedBookWebMapper;
import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.ports.in.ILikedBookService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(value = "/api/liked-books", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class LikedBookController {

    private final ILikedBookService likedBookService;
    private final LikedBookWebMapper likedBookWebMapper;

    @GetMapping("/user/{userId}/book/{bookId}")
    public ResponseEntity<LikedBookResponseDTO> getLikedBookById(@PathVariable Long userId,
                                                                 @PathVariable Long bookId) {
        LikedBookId id = new LikedBookId(userId, bookId);
        LikedBook likedBook = likedBookService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("LikedBook not found"));

        LikedBookResponseDTO dto = likedBookWebMapper.toResponseDto(likedBook);
        dto.add(linkTo(methodOn(LikedBookController.class)
                .getLikedBookById(userId, bookId)).withSelfRel());
        dto.add(linkTo(methodOn(LikedBookController.class)
                .deleteLikedBookById(userId, bookId)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<LikedBookResponseDTO> createLikedBook(
            @Valid @RequestBody LikedBookRequestDTO requestDTO) {

        LikedBook likedBook = likedBookWebMapper.toDomain(requestDTO);
        LikedBook saved = likedBookService.create(likedBook);

        LikedBookResponseDTO dto = likedBookWebMapper.toResponseDto(saved);

        LikedBookId id = new LikedBookId(
                requestDTO.getUserId(),
                requestDTO.getBookId()
        );

        dto.add(linkTo(methodOn(LikedBookController.class).getLikedBookById(id.getUserId(), id.getBookId())).withSelfRel());
        dto.add(linkTo(methodOn(LikedBookController.class).deleteLikedBookById(id.getUserId(), id.getBookId())).withRel("delete"));

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @DeleteMapping("/user/{userId}/book/{bookId}")
    public ResponseEntity<Void> deleteLikedBookById(@PathVariable Long userId,
                                                    @PathVariable Long bookId) {
        LikedBookId id = new LikedBookId(userId, bookId);
        likedBookService.getById(id).ifPresentOrElse(
                value -> likedBookService.delete(id),
                () -> {
                    throw new EntityNotFoundException("LikedBook not found");
                }
        );
        return ResponseEntity.noContent().build();
    }
}
