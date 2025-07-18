package com.bookapp.PersistenceMapperTests;
import com.bookapp.backend.adapter.out.persistence.entity.AvatarEntity;
import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AvatarPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AvatarPersistenceMapperTest {

    private UserPersistenceMapper userPersistenceMapper;
    private AvatarPersistenceMapper avatarPersistenceMapper;

    @BeforeEach
    void setUp() {
        userPersistenceMapper = mock(UserPersistenceMapper.class);
        avatarPersistenceMapper = new AvatarPersistenceMapper(userPersistenceMapper);
    }

    @Test
    void toEntity_shouldMapCorrectly() {
        User userDomain = new User();
        userDomain.setId(10L);
        userDomain.setUsername("user1");

        Avatar avatarDomain = new Avatar();
        avatarDomain.setUser(userDomain);
        avatarDomain.setUserId(10L);
        avatarDomain.setAvatar(99L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(10L);
        userEntity.setUsername("user1");

        when(userPersistenceMapper.toEntity(userDomain)).thenReturn(userEntity);

        AvatarEntity avatarEntity = avatarPersistenceMapper.toEntity(avatarDomain);

        assertEquals(10L, avatarEntity.getUserId());
        assertEquals(userEntity, avatarEntity.getUser());
        assertEquals(99L, avatarEntity.getAvatar());
        verify(userPersistenceMapper).toEntity(userDomain);
    }

    @Test
    void toDomain_shouldMapCorrectly() {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(20L);
        userEntity.setUsername("user2");

        AvatarEntity avatarEntity = new AvatarEntity();
        avatarEntity.setUserId(20L);
        avatarEntity.setUser(userEntity);
        avatarEntity.setAvatar(50L);

        User userDomain = new User();
        userDomain.setId(20L);
        userDomain.setUsername("user2");

        when(userPersistenceMapper.toDomain(userEntity)).thenReturn(userDomain);

        Avatar avatarDomain = avatarPersistenceMapper.toDomain(avatarEntity);

        assertEquals(20L, avatarDomain.getUserId());
        assertEquals(userDomain, avatarDomain.getUser());
        assertEquals(50L, avatarDomain.getAvatar());
        verify(userPersistenceMapper).toDomain(userEntity);
    }
}
