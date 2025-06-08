package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorBookEntity;
import com.bookapp.backend.domain.model.book.AuthorBook;
import com.bookapp.backend.domain.model.id.AuthorBookId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorBookPersistenceMapper {

    private final AuthorPersistenceMapper authorMapper;
    private final BookPersistenceMapper bookMapper;

    public AuthorBook toDomain(AuthorBookEntity entity) {
        if (entity == null) return null;
        AuthorBook authorBook = new AuthorBook();
        authorBook.setId(entity.getId().getId());
        authorBook.setAuthor(authorMapper.toDomain(entity.getAuthor()));
        authorBook.setBook(bookMapper.toDomain(entity.getBook()));

        return authorBook;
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
