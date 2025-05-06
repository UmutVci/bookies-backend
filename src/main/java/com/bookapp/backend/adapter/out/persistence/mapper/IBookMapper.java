package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.response.BookResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.domain.model.book.Book;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IBookMapper extends IBaseMapper<Book, BookEntity, BookResponseDTO, BookResponseDTO> {
    IBookMapper INSTANCE = Mappers.getMapper(IBookMapper.class);
}
