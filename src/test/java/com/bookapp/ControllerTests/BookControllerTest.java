package com.bookapp.ControllerTests;

import com.bookapp.backend.application.service.BookUseCases;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookControllerTest {

    @Mock
    private IBookRepository bookRepository;

    @InjectMocks
    private BookUseCases bookUseCases;

    private Book exampleBook;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        exampleBook = new Book();
        exampleBook.setId(1L);
        exampleBook.setTitle("Example Book");
        // Falls nötig, weitere Felder setzen
    }

    @Test
    void testGetAll_ReturnsAllBooks() {
        List<Book> books = List.of(exampleBook, new Book());
        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookUseCases.getAll();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void testGetById_BookExists_ReturnsBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(exampleBook));

        Optional<Book> result = bookUseCases.getById(1L);

        assertTrue(result.isPresent());
        assertEquals(exampleBook, result.get());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testGetById_BookNotFound_ThrowsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            bookUseCases.getById(1L);
        });

        assertEquals("Book with id 1 was not found", thrown.getMessage());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testCreate_SavesAndReturnsBook() {
        when(bookRepository.save(exampleBook)).thenReturn(exampleBook);

        Book result = bookUseCases.create(exampleBook);

        assertEquals(exampleBook, result);
        verify(bookRepository, times(1)).save(exampleBook);
    }

    @Test
    void testDelete_BookExists_DeletesBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(exampleBook));
        doNothing().when(bookRepository).deleteById(1L);

        bookUseCases.delete(1L);

        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDelete_BookNotFound_ThrowsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            bookUseCases.delete(1L);
        });

        assertEquals("Book with id 1 was not found", thrown.getMessage());
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, never()).deleteById(anyLong());
    }

    @Test
    void testUpdate_BookExists_UpdatesBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(exampleBook));
        when(bookRepository.update(exampleBook, 1L)).thenReturn(exampleBook);

        Book result = bookUseCases.update(1L, exampleBook);

        assertEquals(exampleBook, result);
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).update(exampleBook, 1L);
    }

    @Test
    void testUpdate_BookNotFound_ThrowsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException thrown = assertThrows(EntityNotFoundException.class, () -> {
            bookUseCases.update(1L, exampleBook);
        });

        assertEquals("Book with id 1 was not found", thrown.getMessage());
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, never()).update(any(Book.class), anyLong());
    }

    @Test
    void testGetBooksPaging_ReturnsPage() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Book> bookPage = new PageImpl<>(List.of(exampleBook));

        when(bookRepository.findAll(pageable)).thenReturn(bookPage);

        Page<Book> result = bookUseCases.getBooksPaging(0, 10);

        assertEquals(1, result.getContent().size());
        assertEquals(exampleBook, result.getContent().get(0));
        verify(bookRepository, times(1)).findAll(pageable);
    }


    @Test
    void testSearchBook_ReturnsPage() {
        Pageable pageable = PageRequest.of(0, 5);
        Page<Book> bookPage = new PageImpl<>(List.of(exampleBook));

        when(bookRepository.searchBook("example", pageable)).thenReturn(bookPage);

        // Burada parametre olarak boş listeleri veriyoruz
        Page<Book> result = bookUseCases.searchBook("example", Collections.emptyList(), Collections.emptyList(), 0, 5);

        assertEquals(1, result.getContent().size());
        assertEquals(exampleBook, result.getContent().get(0));
        verify(bookRepository, times(1)).searchBook("example", pageable);
    }


}
