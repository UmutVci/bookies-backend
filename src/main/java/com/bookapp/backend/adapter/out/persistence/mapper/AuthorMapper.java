package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.AuthorDto;
import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.domain.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface AuthorMapper extends IBaseMapper <Author, AuthorEntity, AuthorDto> {
    AuthorMapper INSTANCE = Mappers.getMapper(AuthorMapper.class);
}
