package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.comment.CommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.comment.CommentUpdateRequestDTO;
import com.bookapp.backend.domain.model.book.Comment;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.ICommentService;
import com.bookapp.backend.adapter.in.web.dto.response.comment.CommentResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.CommentWebMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(value = "/api/comments", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class CommentController {

    private final ICommentService commentService;
    private final CommentWebMapper commentWebMapper;

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDTO> getCommentById(@PathVariable Long id) {
        Comment comment = commentService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Comment with id " + id + " not found"));

        CommentResponseDTO response = commentWebMapper.toResponseDto(comment);
        response.add(linkTo(methodOn(CommentController.class).getCommentById(id)).withSelfRel());
        response.add(linkTo(methodOn(CommentController.class).updateCommentById(id, new CommentUpdateRequestDTO())).withRel("update"));
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<CommentResponseDTO> createComment(
            @Valid @RequestBody CommentCreateRequestDTO createRequestDTO,
            @AuthenticationPrincipal User userDetails) {

        Comment comment = commentWebMapper.toDomain(createRequestDTO);
        Long userId = userDetails.getId();
        comment.setUser(new User(userId));

        Comment saved = commentService.create(comment);

        CommentResponseDTO response = commentWebMapper.toResponseDto(saved);

        response.add(linkTo(methodOn(CommentController.class).getCommentById(saved.getId())).withSelfRel());
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/{id}")
    @PreAuthorize("@commentSecurity.isCommentOwner(#id, authentication.principal.id)")
    public ResponseEntity<CommentResponseDTO> updateCommentById(@PathVariable Long id,
                                                                @Valid @RequestBody CommentUpdateRequestDTO updateRequestDTO) {
        Comment updatedComment = commentWebMapper.toDomain(updateRequestDTO);
        Comment updated = commentService.update(id, updatedComment);
        CommentResponseDTO response = commentWebMapper.toResponseDto(updated);

        response.add(linkTo(methodOn(CommentController.class).getCommentById(id)).withSelfRel());
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@commentSecurity.isCommentOwner(#id, authentication.principal.id)")
    public ResponseEntity<?> deleteCommentById(@PathVariable Long id) {
        commentService.getById(id).ifPresentOrElse(value -> {
                    commentService.delete(id);
                },
                () -> {
                    throw new EntityNotFoundException("Comment with id " + id + " not found");
                }
        );
        return ResponseEntity.noContent().build();
    }
}
