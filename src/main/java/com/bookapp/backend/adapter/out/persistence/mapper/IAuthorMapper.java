package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.author.AuthorResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.domain.model.book.Author;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IAuthorMapper extends IBaseMapper<Author, AuthorEntity, AuthorCreateRequestDTO, AuthorResponseDTO> {
    IAuthorMapper INSTANCE = Mappers.getMapper(IAuthorMapper.class);
}
