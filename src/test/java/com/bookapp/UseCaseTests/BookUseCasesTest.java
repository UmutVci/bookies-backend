package com.bookapp.UseCaseTests;

import com.bookapp.backend.application.service.BookUseCases;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class BookUseCasesTest {

    @Autowired
    private BookUseCases bookUseCases;

    @Autowired
    private IBookRepository bookRepository;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        // Temiz başlangıç
        bookRepository.findAll().forEach(book -> bookRepository.deleteById(book.getId()));

        sampleBook = new Book(
                "Test Title",
                "1234567890",
                "Test Author",
                "A book for testing",
                "http://image.url",
                123,
                "Test Publisher",
                2020,
                "Test Genre",
                "EN"
        );
    }

    @Test
    void testCreateBook() {
        Book saved = bookUseCases.create(sampleBook);
        assertNotNull(saved);
        assertEquals("Test Title", saved.getTitle());
    }

    @Test
    void testGetAllBooks() {
        bookUseCases.create(sampleBook);
        List<Book> allBooks = bookUseCases.getAll();
        assertEquals(1, allBooks.size());
    }

    @Test
    void testGetByIdSuccess() {
        Book saved = bookUseCases.create(sampleBook);
        Optional<Book> found = bookUseCases.getById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Author", found.get().getAuthor());
    }

    @Test
    void testGetByIdNotFound() {
        assertThrows(EntityNotFoundException.class, () -> bookUseCases.getById(999L));
    }

    @Test
    void testUpdateBookSuccess() {
        Book saved = bookUseCases.create(sampleBook);
        saved.setTitle("Updated Title");

        Book updated = bookUseCases.update(saved.getId(), saved);
        assertEquals("Updated Title", updated.getTitle());
    }

    @Test
    void testUpdateBookNotFound() {
        assertThrows(EntityNotFoundException.class, () -> bookUseCases.update(999L, sampleBook));
    }

    @Test
    void testDeleteBookSuccess() {
        Book saved = bookUseCases.create(sampleBook);
        assertDoesNotThrow(() -> bookUseCases.delete(saved.getId()));
    }

    @Test
    void testDeleteBookNotFound() {
        assertThrows(EntityNotFoundException.class, () -> bookUseCases.delete(999L));
    }

    @Test
    void testGetBooksPaging() {
        bookUseCases.create(sampleBook);
        bookUseCases.create(new Book("Second Book", "2222222222", "Author 2", "Desc", "", 100, "Pub", 2010, "Genre", "EN"));

        Page<Book> page = bookUseCases.getBooksPaging(0, 1);
        assertEquals(1, page.getContent().size());
    }

    @Test
    void testSearchBooks() {
        bookUseCases.create(sampleBook);
        Page<Book> page = bookUseCases.searchBook("Test", List.of(), List.of(), 0, 10); // BOŞ filtrelerle test
        assertFalse(page.isEmpty());
    }

    @Test
    void testGetPopularBooks() {
        bookUseCases.create(sampleBook);
        List<Book> popularBooks = bookUseCases.getPopularBooks();
        assertFalse(popularBooks.isEmpty());
    }

    @Test
    void testFindByGenreAndLanguage() {
        bookUseCases.create(sampleBook);
        Page<Book> page = bookUseCases.findByGenreAndLanguage("Test Genre", "EN", 0, 10);
        assertFalse(page.isEmpty());
    }

    @Test
    void testGetGenresFromAllBooks() {
        bookUseCases.create(sampleBook);
        List<String> genres = bookUseCases.getGenresFromAllBooks();
        assertTrue(genres.contains("Test Genre"));
    }

    @Test
    void testGetLanguagesFromAllBooks() {
        bookUseCases.create(sampleBook);
        List<String> languages = bookUseCases.getLanguagesFromAllBooks();
        assertTrue(languages.contains("EN"));
    }
}
