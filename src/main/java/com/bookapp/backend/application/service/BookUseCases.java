package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.in.IBookService;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookUseCases implements IBookService {

    private final IBookRepository bookRepository;

    @Override
    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> getById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Book update(Long id, Book book) {
        return bookRepository.update(book, id);
    }
}
