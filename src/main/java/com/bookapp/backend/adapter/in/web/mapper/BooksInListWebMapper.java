package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.list.BooksInListRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BooksInListResponseDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.list.BooksInList;
import com.bookapp.backend.domain.model.list.List;
import org.springframework.stereotype.Component;

@Component
public class BooksInListWebMapper {

    public BooksInList toDomain(BooksInListRequestDTO dto) {
        return new BooksInList(
                dto.getId(),
                new List(dto.getListId()),
                new Book(dto.getBookId())
        );
    }

    public BooksInListResponseDTO toResponseDto(BooksInList entity) {
        BooksInListResponseDTO dto = new BooksInListResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setBookId(entity.getBook().getId());
        dto.setListId(entity.getList().getId());
        return dto;
    }
}
