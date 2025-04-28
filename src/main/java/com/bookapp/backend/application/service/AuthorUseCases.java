package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.in.IAuthorService;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorUseCases implements IAuthorService {

    private final IAuthorRepository authorRepository;

    @Override
    public List<Author> getAll() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> getById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author create(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    public Author update(Long id, Author author) {
        return authorRepository.update(author, id);
    }
}
