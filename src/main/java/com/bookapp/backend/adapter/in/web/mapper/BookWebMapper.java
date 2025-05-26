package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.book.*;
import com.bookapp.backend.adapter.in.web.dto.response.
import com.bookapp.backend.adapter.in.web.dto.response.book.BookResponseDTO;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.Book;
import org.springframework.stereotype.Component;

@Component
public class BookWebMapper {

    public Book toDomain(BookRequestDTO dto) {
        return new Book(
                dto.getId(),
                dto.getTitle(),
                dto.getIsbn(),
                new Author(dto.getAuthorId())
        );
    }

    public BookResponseDTO toResponseDto(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setAuthorName(book.getAuthor().getName());
        return dto;
    }
}