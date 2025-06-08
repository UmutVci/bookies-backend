package com.bookapp.AuthenticationTests;

import com.bookapp.backend.adapter.in.web.controller.AuthController;
import com.bookapp.backend.adapter.in.web.dto.request.user.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.user.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.user.UserLoginResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.user.UserRegisterResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.UserWebLoginMapper;
import com.bookapp.backend.adapter.in.web.mapper.UserWebRegisterMapper;
import com.bookapp.backend.application.service.AuthUseCases;
import com.bookapp.backend.application.service.JwtUseCases;
import com.bookapp.backend.domain.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    private JwtUseCases jwtService;
    private UserWebLoginMapper userWebLoginMapper;
    private UserWebRegisterMapper userWebRegisterMapper;
    private AuthUseCases authService;
    private AuthController controller;

    @BeforeEach
    void setUp() {
        jwtService = mock(JwtUseCases.class);
        userWebLoginMapper = mock(UserWebLoginMapper.class);
        userWebRegisterMapper = mock(UserWebRegisterMapper.class);
        authService = mock(AuthUseCases.class);
        controller = new AuthController(jwtService, userWebLoginMapper, userWebRegisterMapper, authService);
    }

    @Test
    void login_shouldReturnTokenAndUserInfo() {
        // Arrange
        UserLoginRequestDTO dto = new UserLoginRequestDTO();
        User user = new User(1L);
        user.setUsername("testuser");

        when(userWebLoginMapper.toDomain(dto)).thenReturn(user);
        when(authService.login(user)).thenReturn(user);
        when(jwtService.generateToken(user)).thenReturn("fake-jwt-token");

        // Act
        ResponseEntity<UserLoginResponseDTO> response = controller.login(dto);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("testuser", response.getBody().getUsername());
        assertEquals("fake-jwt-token", response.getBody().getToken());
    }

    @Test
    void register_shouldReturnCreatedUser() {
        // Arrange
        UserRegisterRequestDTO dto = new UserRegisterRequestDTO();

        User user = new User(1L);
        user.setUsername("testuser");

        UserRegisterResponseDTO responseDto = new UserRegisterResponseDTO();
        responseDto.setId(1L);
        responseDto.setUsername("testuser");

        when(userWebRegisterMapper.toDomain(dto)).thenReturn(user);
        when(authService.register(user)).thenReturn(user);
        when(userWebRegisterMapper.toRegisterResponseDto(user)).thenReturn(responseDto);

        // Act
        ResponseEntity<UserRegisterResponseDTO> response = controller.register(dto);

        // Assert
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("testuser", response.getBody().getUsername());
    }

    @Test
    void logout_shouldReturnNoContent() {
        // Act
        ResponseEntity<?> response = controller.logout();

        // Assert
        assertEquals(204, response.getStatusCodeValue());
    }
}
