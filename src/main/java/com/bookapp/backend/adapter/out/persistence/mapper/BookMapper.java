package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.BookDto;
import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.domain.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper

public interface BookMapper extends IBaseMapper<Book, BookEntity, BookDto> {
    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);
}
