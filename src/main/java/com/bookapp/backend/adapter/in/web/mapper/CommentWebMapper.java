package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.comment.CommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.comment.CommentResponseDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.book.Comment;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class CommentWebMapper {

    public Comment toDomain(CommentCreateRequestDTO dto) {
        return new Comment(
                dto.getId(),
                new User(dto.getUserId()),
                new Book(dto.getBookId()),
                dto.getScore(),
                dto.getComment()
        );
    }

    public CommentResponseDTO toResponseDto(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setUpdatedAt(comment.getUpdatedAt());
        dto.setComment(comment.getComment());
        dto.setScore(comment.getScore());
        dto.setUserId(comment.getUser().getId());
        dto.setBookId(comment.getBook().getId());
        dto.setUsername(comment.getUser().getUsername());
        return dto;
    }
}
