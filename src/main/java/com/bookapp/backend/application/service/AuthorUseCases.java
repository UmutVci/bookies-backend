package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.in.IAuthorService;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
        return Optional.of(
                authorRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Author with id " + id + " was not found"))
        );
    }

    @Override
    public Author create(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public void delete(Long id) {
        ensureAuthorExists(id);
        authorRepository.deleteById(id);
    }

    @Override
    public Author update(Long id, Author author) {
        ensureAuthorExists(id);
        return authorRepository.update(author, id);
    }

    private void ensureAuthorExists(Long id) {
        if (authorRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException("Author with id " + id + " was not found");
        }
    }

    @Override
    public Page<Author> searchAuthor(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return authorRepository.searchAuthor(name,pageable);
    }
}
