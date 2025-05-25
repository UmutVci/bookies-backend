package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.domain.model.book.Author;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorPersistenceMapper {

    public Author toDomain(AuthorEntity entity) {
        if (entity == null) return null;
        return new Author(
                entity.getId(),
                entity.getName(),
                entity.getDescription()
        );
    }

    public AuthorEntity toEntity(Author domain) {
        if (domain == null) return null;
        AuthorEntity entity = new AuthorEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        return entity;
    }
}
