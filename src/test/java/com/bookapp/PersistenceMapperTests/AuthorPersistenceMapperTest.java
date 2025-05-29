package com.bookapp.PersistenceMapperTests;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorPersistenceMapper;
import com.bookapp.backend.domain.model.book.Author;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthorPersistenceMapperTest {

    private final AuthorPersistenceMapper mapper = new AuthorPersistenceMapper();

    @Test
    void testToDomain() {
        AuthorEntity entity = new AuthorEntity();
        entity.setId(1L);
        entity.setName("Max Mustermann");
        entity.setDescription("Bestseller Autor");

        Author domain = mapper.toDomain(entity);

        assertNotNull(domain);
        assertEquals(1L, domain.getId());
        assertEquals("Max Mustermann", domain.getName());
        assertEquals("Bestseller Autor", domain.getDescription());
    }

    @Test
    void testToEntity() {
        Author domain = new Author(2L, "Erika Musterfrau", "Expertin für Romane");

        AuthorEntity entity = mapper.toEntity(domain);

        assertNotNull(entity);
        assertEquals(2L, entity.getId());
        assertEquals("Erika Musterfrau", entity.getName());
        assertEquals("Expertin für Romane", entity.getDescription());
    }

    @Test
    void testToDomain_withNull() {
        assertNull(mapper.toDomain(null));
    }

    @Test
    void testToEntity_withNull() {
        assertNull(mapper.toEntity(null));
    }
}
