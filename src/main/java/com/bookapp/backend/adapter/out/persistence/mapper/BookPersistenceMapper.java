package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.domain.model.book.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookPersistenceMapper {

    private final AuthorPersistenceMapper authorMapper;

    public Book toDomain(BookEntity entity) {
        if (entity == null) return null;
        Book newBook = new Book();
        newBook.setId(entity.getId());
        newBook.setTitle(entity.getTitle());
        newBook.setIsbn(entity.getIsbn());
        newBook.setAuthor(authorMapper.toDomain(entity.getAuthor()));
        return newBook;
    }

    public BookEntity toEntity(Book domain) {
        if (domain == null) return null;
        BookEntity entity = new BookEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setIsbn(domain.getIsbn());
        entity.setAuthor(authorMapper.toEntity(domain.getAuthor()));
        return entity;
    }
}

