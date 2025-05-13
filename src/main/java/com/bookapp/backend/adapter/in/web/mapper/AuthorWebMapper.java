package com.bookapp.backend.adapter.in.web.mapper;


import com.bookapp.backend.adapter.in.web.dto.request.AuthorRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.AuthorResponseDTO;
import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.book.Author;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AuthorWebMapper {

    public Author toDomain(AuthorRequestDTO dto) {
        return new Author(
                dto.getId(),
                dto.getName(),
                dto.getDescription()
        );
    }

    public AuthorResponseDTO toResponseDto(Author author) {
        AuthorResponseDTO dto = new AuthorResponseDTO();
        dto.setId(author.getId());
        dto.setCreatedAt(author.getCreatedAt());
        dto.setUpdatedAt(author.getUpdatedAt());
        dto.setName(author.getName());
        dto.setDescription(author.getDescription());

        return dto;
    }
}
