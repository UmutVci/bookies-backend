package com.bookapp.PersistenceMapperTests;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.mapper.BookPersistenceMapper;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookPersistenceMapperTest {

    private AuthorPersistenceMapper authorMapper;
    private BookPersistenceMapper bookMapper;

    @BeforeEach
    void setUp() {
        authorMapper = mock(AuthorPersistenceMapper.class);
        bookMapper = new BookPersistenceMapper(authorMapper);
    }

    @Test
    void testToDomain() {
        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setId(1L);
        authorEntity.setName("J.K. Rowling");
        authorEntity.setDescription("British author");

        BookEntity entity = new BookEntity();
        entity.setId(100L);
        entity.setTitle("Harry Potter");
        entity.setIsbn("123-4567890123");
        entity.setAuthor(authorEntity);

        Author author = new Author("Author Name", "Author Description", Arrays.asList());
        when(authorMapper.toDomain(authorEntity)).thenReturn(author);

        Book book = bookMapper.toDomain(entity);

        assertNotNull(book);
        assertEquals(100L, book.getId());
        assertEquals("Harry Potter", book.getTitle());
        assertEquals("123-4567890123", book.getIsbn());
        assertEquals(author, book.getAuthor());
    }

    @Test
    void testToEntity() {
        Author author = new Author("Author Name", "Author Description", Arrays.asList());
        Book book = new Book("Harry Potter", "ISBN12345", author, "A great book", "url-to-cover-image", 300, "Publisher Name", 2022);

        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setId(1L);
        authorEntity.setName("J.K. Rowling");
        authorEntity.setDescription("British author");

        when(authorMapper.toEntity(author)).thenReturn(authorEntity);

        BookEntity entity = bookMapper.toEntity(book);

        assertNotNull(entity);
        assertEquals("Harry Potter", entity.getTitle());
        assertEquals("ISBN12345", entity.getIsbn());
        assertEquals(authorEntity, entity.getAuthor());
    }

    @Test
    void testNullInput() {
        assertNull(bookMapper.toDomain(null));
        assertNull(bookMapper.toEntity(null));
    }
}
