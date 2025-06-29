package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.domain.model.id.LikedCommentId;
import com.bookapp.backend.domain.model.likedcomment.LikedComment;
import com.bookapp.backend.adapter.in.web.dto.request.comment.LikedCommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.comment.LikedCommentResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class LikedCommentWebMapper {

    public LikedComment toDomain(LikedCommentCreateRequestDTO dto) {
        return new LikedComment(new LikedCommentId(dto.getUserId(), dto.getCommentId()));
    }

    public LikedCommentResponseDTO toDto(LikedComment domain) {
        LikedCommentResponseDTO dto = new LikedCommentResponseDTO();
        dto.setUserId(domain.getId().getUserId());
        dto.setCommentId(domain.getId().getCommentId());
        return dto;
    }
}
