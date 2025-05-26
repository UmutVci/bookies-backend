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
        return new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getIsbn(),
                authorMapper.toDomain(entity.getAuthor()) // ✔ doğru yazar
        );
    }

    public BookEntity toEntity(Book domain) {
        if (domain == null) return null;
        BookEntity entity = new BookEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setIsbn(domain.getIsbn());
        entity.setAuthor(authorMapper.toEntity(domain.getAuthor())); // ✔ set etmeyi unutma
        return entity;
    }
}
