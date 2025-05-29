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

        Author author = new Author(1L, "Author Name","Author Description");
        Book book = new Book(2L, "Book Title","2131-12313",author);

        when(authorMapper.toDomain(authorEntity)).thenReturn(author);
        when(bookMapper.toDomain(bookEntity)).thenReturn(book);

        AuthorBook domain = mapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(2L, domain.getId());
        assertEquals(author, domain.getAuthor());
        assertEquals(book, domain.getBook());
    }

    @Test
    void testToEntity() {
        Author author = new Author(1L, "Author Name","Author Description");
        Book book = new Book(2L, "Book Title","2131-12313",author);
        AuthorBook domain = new AuthorBook(2L, author, book);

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
