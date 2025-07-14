package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.id.BooksStatusId;
import com.bookapp.backend.domain.model.status.BooksStatus;
import com.bookapp.backend.domain.ports.in.IBooksStatusService;
import com.bookapp.backend.domain.ports.out.IBooksStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BooksStatusUseCases implements IBooksStatusService {
    private final IBooksStatusRepository repository;
    @Override
    public List<BooksStatus> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<BooksStatus> getById(BooksStatusId booksStatusId) {
        return repository.findById(booksStatusId);
    }

    @Override
    public BooksStatus create(BooksStatus object) {
        return repository.save(object);
    }

    @Override
    public void delete(BooksStatusId booksStatusId) {
        repository.deleteById(booksStatusId);
    }

    @Override
    public BooksStatus update(BooksStatusId booksStatusId, BooksStatus object) {
        return repository.save(object);
    }
}
