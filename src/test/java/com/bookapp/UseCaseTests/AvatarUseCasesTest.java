package com.bookapp.UseCaseTests;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IAvatarRepository;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import com.bookapp.backend.application.service.AvatarUseCases;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AvatarUseCasesTest {

    private IAvatarRepository avatarRepository;
    private IUserRepository userRepository;
    private AvatarUseCases avatarUseCases;

    @BeforeEach
    void setUp() {
        avatarRepository = mock(IAvatarRepository.class);
        userRepository = mock(IUserRepository.class);
        avatarUseCases = new AvatarUseCases(avatarRepository, userRepository);
    }

    @Test
    void create_shouldSaveAvatar_whenUserExists() {
        User user = new User();
        user.setId(1L);

        Avatar avatar = new Avatar();
        avatar.setUser(user);
        avatar.setAvatar(100L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(avatarRepository.save(avatar)).thenReturn(avatar);

        Avatar saved = avatarUseCases.create(avatar);

        assertNotNull(saved);
        verify(userRepository).findById(1L);
        verify(avatarRepository).save(avatar);
    }

    @Test
    void create_shouldThrow_whenUserNotFound() {
        User user = new User();
        user.setId(1L);

        Avatar avatar = new Avatar();
        avatar.setUser(user);

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> avatarUseCases.create(avatar));
        verify(avatarRepository, never()).save(any());
    }

    @Test
    void getById_shouldReturnAvatar_whenFound() {
        User user = new User();
        user.setId(1L);

        Avatar avatar = new Avatar();
        avatar.setUser(user);

        when(avatarRepository.findById(1L)).thenReturn(Optional.of(avatar));

        Optional<Avatar> found = avatarUseCases.getById(1L);
        assertTrue(found.isPresent());
        assertEquals(avatar, found.get());
    }

    @Test
    void getById_shouldThrow_whenNotFound() {
        when(avatarRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> avatarUseCases.getById(1L));
    }

    @Test
    void delete_shouldCallDelete_whenAvatarExists() {
        when(avatarRepository.findById(1L)).thenReturn(Optional.of(new Avatar()));

        avatarUseCases.delete(1L);

        verify(avatarRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrow_whenAvatarNotFound() {
        when(avatarRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> avatarUseCases.delete(1L));
        verify(avatarRepository, never()).deleteById(anyLong());
    }

    @Test
    void update_shouldUpdateAvatar_whenExists() {
        User user = new User();
        user.setId(1L);

        Avatar avatar = new Avatar();
        avatar.setUser(user);
        avatar.setAvatar(10L);

        when(avatarRepository.findById(1L)).thenReturn(Optional.of(avatar));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(avatarRepository.update(avatar, 1L)).thenReturn(avatar);

        Avatar updated = avatarUseCases.update(1L, avatar);

        assertEquals(avatar, updated);
        verify(avatarRepository).update(avatar, 1L);
    }

    @Test
    void update_shouldThrow_whenAvatarNotFound() {
        User user = new User();
        user.setId(1L);
        Avatar avatar = new Avatar();
        avatar.setUser(user);

        when(avatarRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> avatarUseCases.update(1L, avatar));
        verify(avatarRepository, never()).update(any(), anyLong());
    }

    @Test
    void update_shouldThrow_whenUserNotFound() {
        User user = new User();
        user.setId(1L);
        Avatar avatar = new Avatar();
        avatar.setUser(user);

        when(avatarRepository.findById(1L)).thenReturn(Optional.of(avatar));
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> avatarUseCases.update(1L, avatar));
        verify(avatarRepository, never()).update(any(), anyLong());
    }

    @Test
    void getAll_shouldReturnList() {
        when(avatarRepository.findAll()).thenReturn(List.of(new Avatar(), new Avatar()));

        List<Avatar> avatars = avatarUseCases.getAll();

        assertEquals(2, avatars.size());
        verify(avatarRepository).findAll();
    }
}
