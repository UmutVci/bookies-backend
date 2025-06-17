package com.bookapp.WebMapperTests;

import com.bookapp.backend.adapter.in.web.dto.request.book.BookCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.book.BookUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookShortResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.BookWebMapper;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.Book;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookWebMapperTest {

    private final BookWebMapper mapper = new BookWebMapper();

    @Test
    void testToShortDto() {
        Book book = new Book();
        book.setId(1L);
        book.setTitle("Test Title");
        book.setIsbn("1234567890123");

        BookShortResponseDTO dto = mapper.toShortDto(book);

        assertEquals(1L, dto.getId());
        assertEquals("Test Title", dto.getTitle());
        assertEquals("1234567890123", dto.getIsbn());
    }

    @Test
    void testToDomainFromCreateDto() {
        BookCreateRequestDTO dto = new BookCreateRequestDTO();
        dto.setTitle("Book Title");
        dto.setIsbn("1111111111111");
        dto.setAuthorId(2L);
        dto.setDescription("Test description");
        dto.setCoverImageUrl("http://cover.jpg");
        dto.setPageCount(321);
        dto.setPublisher("Test Publisher");
        dto.setPublishedYear(2023);

        Book book = mapper.toDomain(dto);

        assertEquals("Book Title", book.getTitle());
        assertEquals("1111111111111", book.getIsbn());
        assertEquals(2L, book.getAuthor().getId());
        assertEquals("Test description", book.getDescription());
        assertEquals("http://cover.jpg", book.getCoverImageUrl());
        assertEquals(321, book.getPageCount());
        assertEquals("Test Publisher", book.getPublisher());
        assertEquals(2023, book.getPublishedYear());
    }

    @Test
    void testToDomainFromUpdateDto() {
        BookUpdateRequestDTO dto = new BookUpdateRequestDTO();
        dto.setTitle("Updated Title");
        dto.setIsbn("2222222222222");
        dto.setAuthorId(3L);
        dto.setDescription("Updated description");
        dto.setCoverImageUrl("http://updated.jpg");
        dto.setPageCount(456);
        dto.setPublisher("Updated Publisher");
        dto.setPublishedYear(2024);

        Book book = mapper.toDomain(dto);

        assertEquals("Updated Title", book.getTitle());
        assertEquals("2222222222222", book.getIsbn());
        assertEquals(3L, book.getAuthor().getId());
        assertEquals("Updated description", book.getDescription());
        assertEquals("http://updated.jpg", book.getCoverImageUrl());
        assertEquals(456, book.getPageCount());
        assertEquals("Updated Publisher", book.getPublisher());
        assertEquals(2024, book.getPublishedYear());
    }

    @Test
    void testToResponseDto() {
        Author author = new Author(4L);
        author.setName("Author Name");

        Book book = new Book();
        book.setId(5L);
        book.setTitle("Book Title");
        book.setIsbn("3333333333333");
        book.setAuthor(author);
        book.setDescription("Book description");
        book.setCoverImageUrl("http://image.jpg");
        book.setPageCount(200);
        book.setPublisher("Publisher A");
        book.setPublishedYear(2020);
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());

        BookResponseDTO dto = mapper.toResponseDto(book);

        assertEquals(5L, dto.getId());
        assertEquals("Book Title", dto.getTitle());
        assertEquals("3333333333333", dto.getIsbn());
        assertEquals("Book description", dto.getDescription());
        assertEquals("http://image.jpg", dto.getCoverImageUrl());
        assertEquals(200, dto.getPageCount());
        assertEquals("Publisher A", dto.getPublisher());
        assertEquals(2020, dto.getPublishedYear());
        assertNotNull(dto.getCreatedAt());
        assertNotNull(dto.getUpdatedAt());
        assertEquals(4L, dto.getAuthor().getId());
        assertEquals("Author Name", dto.getAuthor().getName());
    }
}
