package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.CommentDto;
import com.bookapp.backend.adapter.out.persistence.entity.CommentEntity;
import com.bookapp.backend.domain.model.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper

public interface CommentMapper extends IBaseMapper <Comment, CommentEntity, CommentDto> {
    CommentMapper INSTANCE = Mappers.getMapper(CommentMapper.class);
}
