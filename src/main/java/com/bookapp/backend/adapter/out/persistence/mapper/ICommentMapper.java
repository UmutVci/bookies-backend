package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.comment.CommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.comment.CommentResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.CommentEntity;
import com.bookapp.backend.domain.model.book.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ICommentMapper extends IBaseMapper<Comment, CommentEntity, CommentCreateRequestDTO, CommentResponseDTO> {
    ICommentMapper INSTANCE = Mappers.getMapper(ICommentMapper.class);
}
