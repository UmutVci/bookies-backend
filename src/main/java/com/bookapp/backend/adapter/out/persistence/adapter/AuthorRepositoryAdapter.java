package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorRepositoryAdapter implements IAuthorRepository {

    @Override
    public List<Author> findAll() {
        return List.of();
    }

    @Override
    public Optional<Author> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public Author save(Author entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public Author update(Author dto, Long aLong) {
        return null;
    }
}
