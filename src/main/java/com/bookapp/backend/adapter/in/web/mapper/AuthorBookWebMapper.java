package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.author.AuthorBookResponseDTO;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.AuthorBook;
import com.bookapp.backend.domain.model.book.Book;
import org.springframework.stereotype.Component;

@Component
public class AuthorBookWebMapper {

    public AuthorBook toDomain(AuthorBookRequestDTO dto) {
        return new AuthorBook(
                dto.getId(),
                new Author(dto.getAuthorId()),
                new Book(dto.getBookId())
        );
    }

    public AuthorBookResponseDTO toResponseDto(AuthorBook entity) {
        AuthorBookResponseDTO dto = new AuthorBookResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setAuthorId(entity.getAuthor().getId());
        dto.setBookId(entity.getBook().getId());
        return dto;
    }
}
