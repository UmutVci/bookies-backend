package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorBookEntity;
import com.bookapp.backend.domain.model.id.AuthorBookId;
import com.bookapp.backend.domain.model.book.AuthorBook;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorBookPersistenceMapper {

    private final AuthorPersistenceMapper authorMapper;
    private final BookPersistenceMapper bookMapper;

    public AuthorBook toDomain(AuthorBookEntity entity) {
        if (entity == null) return null;
        return new AuthorBook(
                new AuthorBookId(
                         entity.getId().getAuthorId(),
                        entity.getId().getBookId()
                ),
                authorMapper.toDomain(entity.getAuthor()),
                bookMapper.toDomain(entity.getBook())
        );
    }

    public AuthorBookEntity toEntity(AuthorBook domain) {
        if (domain == null) return null;
        AuthorBookEntity entity = new AuthorBookEntity();
        entity.setId(new AuthorBookId(
                domain.getAuthor().getId(),
                domain.getBook().getId()
        ));
        entity.setAuthor(authorMapper.toEntity(domain.getAuthor()));
        entity.setBook(bookMapper.toEntity(domain.getBook()));
        return entity;
    }
}
