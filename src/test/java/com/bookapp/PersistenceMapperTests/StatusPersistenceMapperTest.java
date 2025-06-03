package com.bookapp.PersistenceMapperTests;

import com.bookapp.backend.adapter.out.persistence.entity.StatusEntity;
import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.StatusPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class StatusPersistenceMapperTest {

    private UserPersistenceMapper userMapper;
    private StatusPersistenceMapper mapper;

    @BeforeEach
    void setUp() {
        userMapper = mock(UserPersistenceMapper.class);
        mapper = new StatusPersistenceMapper(userMapper);
    }

    @Test
    void toDomain_shouldMapEntityToDomain() {
        // Arrange
        StatusEntity entity = new StatusEntity();
        UserEntity userEntity = new UserEntity();
        entity.setId(5L);
        entity.setName("Abgebrochen");
        entity.setUser(userEntity);

        User user = new User(1L);
        when(userMapper.toDomain(userEntity)).thenReturn(user);

        // Act
        Status domain = mapper.toDomain(entity);

        // Assert
        assertNotNull(domain);
        assertEquals(5L, domain.getId());
        assertEquals("Abgebrochen", domain.getStatus());
        assertEquals(user, domain.getUser());
    }

    @Test
    void toEntity_shouldMapDomainToEntity() {
        // Arrange
        User user = new User(1L);
        Status domain = new Status(5L, "Wird gelesen", user);

        UserEntity userEntity = new UserEntity();
        when(userMapper.toEntity(user)).thenReturn(userEntity);

        // Act
        StatusEntity entity = mapper.toEntity(domain);

        // Assert
        assertNotNull(entity);
        assertEquals(5L, entity.getId());
        assertEquals("Wird gelesen", entity.getName());
        assertEquals(userEntity, entity.getUser());
    }

    @Test
    void toDomain_shouldReturnNull_whenEntityIsNull() {
        assertNull(mapper.toDomain(null));
    }

    @Test
    void toEntity_shouldReturnNull_whenDomainIsNull() {
        assertNull(mapper.toEntity(null));
    }
}
