package com.bookapp.UseCaseTests;

import com.bookapp.backend.application.service.BookUseCases;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookUseCasesTest {

    private IBookRepository bookRepository;
    private BookUseCases bookUseCases;

    private Book book;

    @BeforeEach
    void setUp() {
        bookRepository = Mockito.mock(IBookRepository.class);
        bookUseCases = new BookUseCases(bookRepository);

        book = new Book();
        book.setId(1L);
        book.setTitle("Test Book");
    }

    @Test
    void testGetAll() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> result = bookUseCases.getAll();

        assertEquals(1, result.size());
        verify(bookRepository).findAll();
    }

    @Test
    void testGetByIdExists() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookUseCases.getById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Book", result.get().getTitle());
    }

    @Test
    void testGetByIdNotFound() {
        when(bookRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> bookUseCases.getById(2L));
    }

    @Test
    void testCreate() {
        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookUseCases.create(book);

        assertNotNull(result);
        assertEquals("Test Book", result.getTitle());
        verify(bookRepository).save(book);
    }

    @Test
    void testDeleteSuccess() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        doNothing().when(bookRepository).deleteById(1L);

        bookUseCases.delete(1L);

        verify(bookRepository).deleteById(1L);
    }

    @Test
    void testDeleteNotFound() {
        when(bookRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> bookUseCases.delete(2L));
    }

    @Test
    void testUpdateSuccess() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.update(book, 1L)).thenReturn(book);

        Book result = bookUseCases.update(1L, book);

        assertNotNull(result);
        verify(bookRepository).update(book, 1L);
    }

    @Test
    void testUpdateNotFound() {
        when(bookRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> bookUseCases.update(2L, book));
    }

    @Test
    void testGetBooksPaging() {
        Page<Book> page = new PageImpl<>(List.of(book));
        when(bookRepository.findAll(PageRequest.of(0, 10))).thenReturn(page);

        Page<Book> result = bookUseCases.getBooksPaging(0, 10);

        assertEquals(1, result.getContent().size());
        verify(bookRepository).findAll(PageRequest.of(0, 10));
    }

    @Test
    void testSearchBook() {
        Page<Book> page = new PageImpl<>(List.of(book));
        when(bookRepository.searchBook("Test", PageRequest.of(0, 10))).thenReturn(page);

        Page<Book> result = bookUseCases.searchBook("Test", 0, 10);

        assertEquals(1, result.getContent().size());
        verify(bookRepository).searchBook("Test", PageRequest.of(0, 10));
    }
}
