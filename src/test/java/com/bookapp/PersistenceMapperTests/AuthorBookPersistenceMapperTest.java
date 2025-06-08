package com.bookapp.PersistenceMapperTests;
import com.bookapp.backend.adapter.out.persistence.entity.AuthorBookEntity;
import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorBookPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.mapper.BookPersistenceMapper;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.AuthorBook;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.id.AuthorBookId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AuthorBookPersistenceMapperTest {

    private AuthorPersistenceMapper authorMapper;
    private BookPersistenceMapper bookMapper;
    private AuthorBookPersistenceMapper mapper;

    @BeforeEach
    void setUp() {
        authorMapper = mock(AuthorPersistenceMapper.class);
        bookMapper = mock(BookPersistenceMapper.class);
        mapper = new AuthorBookPersistenceMapper(authorMapper, bookMapper);
    }

    @Test
    void testToDomain() {
        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setId(1L);
        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(2L);
        AuthorBookId authorBookId = new AuthorBookId(1L, 2L);

        AuthorBookEntity entity = new AuthorBookEntity();
        entity.setId(authorBookId);
        entity.setAuthor(authorEntity);
        entity.setBook(bookEntity);

        Author author = new Author("Author Name", "Author Description", Arrays.asList());
        Book book = new Book( "Title", "ISBN12345", author, "A great book", "url-to-cover-image", 300, "Publisher Name", 2022);

        when(authorMapper.toDomain(authorEntity)).thenReturn(author);
        when(bookMapper.toDomain(bookEntity)).thenReturn(book);

        AuthorBook domain = mapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(author, domain.getAuthor());
        assertEquals(book, domain.getBook());
    }

    @Test
    void testToEntity() {
        Author author = new Author(1L, "Author Name", "Author Description", Arrays.asList());
        Book book = new Book(2L, "Title", "ISBN12345", author, "A great book", "url-to-cover-image", 300, "Publisher Name", 2022);
        AuthorBook domain = new AuthorBook(author, book);

        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setId(1L);
        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(2L);

        when(authorMapper.toEntity(author)).thenReturn(authorEntity);
        when(bookMapper.toEntity(book)).thenReturn(bookEntity);

        AuthorBookEntity entity = mapper.toEntity(domain);

        assertNotNull(entity);
        assertEquals(1L, entity.getId().getAuthorId());
        assertEquals(2L, entity.getId().getBookId());
        assertEquals(authorEntity, entity.getAuthor());
        assertEquals(bookEntity, entity.getBook());
    }
}
