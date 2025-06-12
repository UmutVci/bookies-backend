package com.bookapp.UseCaseTests;
import com.bookapp.backend.application.service.UserDetailsUseCases;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserDetailsUseCasesTest {

    private IUserRepository userRepository;
    private UserDetailsUseCases userDetailsUseCases;

    @BeforeEach
    void setUp() {
        userRepository = mock(IUserRepository.class);
        userDetailsUseCases = new UserDetailsUseCases(userRepository);
    }

    @Test
    void testLoadUserByUsername_existingUser() {
        User user = new User();
        user.setUsername("testuser");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        UserDetails result = userDetailsUseCases.loadUserByUsername("testuser");

        assertEquals("testuser", result.getUsername());
        verify(userRepository).findByUsername("testuser");
    }

    @Test
    void testLoadUserByUsername_notFound() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () ->
                userDetailsUseCases.loadUserByUsername("unknown"));

        assertEquals("User with username unknown was not found", exception.getMessage());
    }
}
