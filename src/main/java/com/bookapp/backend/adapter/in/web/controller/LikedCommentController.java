package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.comment.LikedCommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.mapper.LikedCommentWebMapper;
import com.bookapp.backend.domain.model.id.LikedCommentId;
import com.bookapp.backend.domain.model.likedcomment.LikedComment;
import com.bookapp.backend.domain.ports.in.ILikedCommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/liked-comments")
@RequiredArgsConstructor
public class LikedCommentController {

    private final ILikedCommentService service;
    private final LikedCommentWebMapper mapper;

    @PostMapping
    public ResponseEntity<Void> likeComment(@Valid @RequestBody LikedCommentCreateRequestDTO dto) {
        LikedComment liked = mapper.toDomain(dto);
        service.create(liked);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/user/{userId}/comment/{commentId}/is-liked")
    public ResponseEntity<Boolean> isLiked(@PathVariable Long userId, @PathVariable Long commentId) {
        boolean liked = service.isCommentLiked(userId, commentId);
        return ResponseEntity.ok(liked);
    }

    @GetMapping("/comment/{commentId}/count")
    public ResponseEntity<Long> countLikes(@PathVariable Long commentId) {
        return ResponseEntity.ok(service.countByCommentId(commentId));
    }

    @DeleteMapping("/user/{userId}/comment/{commentId}")
    public ResponseEntity<Void> unlike(@PathVariable Long userId, @PathVariable Long commentId) {
        service.delete(new LikedCommentId(userId, commentId));
        return ResponseEntity.noContent().build();
    }
}
