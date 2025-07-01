package com.bookapp.UseCaseTests;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import com.bookapp.backend.application.service.AuthUseCases;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthUseCasesTest {

    @Mock
    private IUserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthUseCases authUseCases;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPassword("encodedPassword");
    }

    // ---- REGISTER TESTS ----

    @Test
    void testRegisterSuccess() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.empty());
        when(userRepository.save(user)).thenReturn(user);

        User result = authUseCases.register(user);

        assertNotNull(result);
        verify(userRepository).save(user);
    }

    @Test
    void testRegisterUsernameTaken() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));

        assertThrows(DataIntegrityViolationException.class, () -> authUseCases.register(user));
        verify(userRepository, never()).save(any());
    }

    @Test
    void testRegisterEmailTaken() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));

        assertThrows(DataIntegrityViolationException.class, () -> authUseCases.register(user));
        verify(userRepository, never()).save(any());
    }

    // ---- LOGIN TESTS ----

    @Test
    void testLoginSuccess() {
        user.setPassword("rawPassword");

        User existing = new User();
        existing.setUsername("testuser");
        existing.setPassword("encodedPassword");

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(existing));
        when(passwordEncoder.matches("rawPassword", "encodedPassword")).thenReturn(true);

        User input = new User();
        input.setUsername("testuser");
        input.setPassword("rawPassword");

        User result = authUseCases.login(input);

        assertNotNull(result);
        assertEquals(existing.getUsername(), result.getUsername());
        verify(userRepository).findByUsername("testuser");
    }

    @Test
    void testLoginUserNotFound() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        User input = new User();
        input.setUsername("unknown");
        input.setPassword("any");

        assertThrows(UsernameNotFoundException.class, () -> authUseCases.login(input));
    }

    @Test
    void testLoginInvalidPassword() {
        User existing = new User();
        existing.setUsername("testuser");
        existing.setPassword("encodedPassword");

        User input = new User();
        input.setUsername("testuser");
        input.setPassword("wrongPassword");

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(existing));
        when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> authUseCases.login(input));
    }
}
