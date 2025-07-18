package com.bookapp.ControllerTests;

import com.bookapp.backend.adapter.in.web.controller.AvatarController;
import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;

import com.bookapp.backend.adapter.in.web.mapper.AvatarWebMapper;
import com.bookapp.backend.application.config.RestExceptionHandler;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.IAvatarService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AvatarControllerTest {

    private MockMvc mockMvc;
    private IAvatarService avatarService;
    private AvatarWebMapper mapper;
    private AvatarController avatarController;

    @BeforeEach
    void setUp() {
        avatarService = mock(IAvatarService.class);
        mapper = mock(AvatarWebMapper.class);
        avatarController = new AvatarController(avatarService, mapper);

        mockMvc = MockMvcBuilders.standaloneSetup(avatarController)
                .setControllerAdvice(new RestExceptionHandler())  // Exception handler'ı buraya ekle
                .build();
    }

    @Test
    void getAvatarById_shouldReturnAvatarResponse() throws Exception {
        Long userId = 1L;
        Avatar avatar = new Avatar();
        avatar.setUserId(userId);

        User user = new User();
        user.setId(userId);
        avatar.setUser(user);

        AvatarResponseDto responseDto = new AvatarResponseDto();
        // Gerekli alanları responseDto'ya set edebilirsin

        when(avatarService.getById(userId)).thenReturn(Optional.of(avatar));
        when(mapper.toResponseDto(avatar)).thenReturn(responseDto);

        mockMvc.perform(get("/api/avatar/{userId}", userId))
                .andExpect(status().isOk());
        // Buraya jsonPath kontrolleri ekleyebilirsin

        verify(avatarService).getById(userId);
        verify(mapper).toResponseDto(avatar);
    }

    @Test
    void getAvatarById_whenNotFound_shouldReturn404() throws Exception {
        Long userId = 999L;
        when(avatarService.getById(userId)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/avatar/{userId}", userId))
                .andExpect(status().isNotFound());

        verify(avatarService).getById(userId);
        verifyNoInteractions(mapper);
    }

    @Test
    @WithMockUser(username = "user", authorities = {"ROLE_USER"})
    void updateBook_shouldReturnUpdatedAvatar() throws Exception {
        Long avatarId = 1L;

        AvatarUpdateDto updateDto = new AvatarUpdateDto();
        // updateDto alanlarını doldurabilirsin

        Avatar domainAvatar = new Avatar();
        domainAvatar.setUserId(avatarId);

        Avatar updatedAvatar = new Avatar();
        updatedAvatar.setUserId(avatarId);

        AvatarResponseDto responseDto = new AvatarResponseDto();

        when(mapper.toDomain(any(AvatarUpdateDto.class))).thenReturn(domainAvatar);
        when(avatarService.update(eq(avatarId), eq(domainAvatar))).thenReturn(updatedAvatar);
        when(mapper.toResponseDto(updatedAvatar)).thenReturn(responseDto);

        mockMvc.perform(put("/api/avatar/{id}", avatarId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"userId\": 1, \"avatar\": 50 }")) // JSON'u kendi dto'na göre ayarla
                .andExpect(status().isOk());

        verify(mapper).toDomain(any(AvatarUpdateDto.class));
        verify(avatarService).update(avatarId, domainAvatar);
        verify(mapper).toResponseDto(updatedAvatar);
    }
}
