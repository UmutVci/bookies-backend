package com.bookapp.ControllerTests;

import com.bookapp.backend.adapter.in.web.controller.AvatarController;
import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;
import com.bookapp.backend.adapter.in.web.mapper.AvatarWebMapper;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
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
                .setControllerAdvice(new com.bookapp.backend.application.config.GlobalExceptionHandler())  // Exception handler ekle
                .build();
    }

    @Test
    void getAvatarById_shouldReturnAvatarResponse() throws Exception {
        Long avatarId = 1L;
        Avatar avatar = new Avatar();
        avatar.setId(avatarId);
        // user ve userId yok modelde, test etmiyoruz

        AvatarResponseDto responseDto = new AvatarResponseDto();
        responseDto.setId(avatarId);
        responseDto.setAvatar("testAvatar");

        when(avatarService.getById(avatarId)).thenReturn(Optional.of(avatar));
        when(mapper.toResponseDto(avatar)).thenReturn(responseDto);

        mockMvc.perform(get("/api/avatars/{id}", avatarId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(avatarId))
                .andExpect(jsonPath("$.avatar").value("testAvatar"));

        verify(avatarService).getById(avatarId);
        verify(mapper).toResponseDto(avatar);
    }

    @Test
    void getAvatarById_whenNotFound_shouldReturn404() throws Exception {
        Long avatarId = 999L;
        when(avatarService.getById(avatarId)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/avatars/{id}", avatarId))
                .andExpect(status().isNotFound());

        verify(avatarService).getById(avatarId);
        verifyNoInteractions(mapper);
    }

    @Test
    @WithMockUser(username = "user", authorities = {"ROLE_USER"})
    void updateAvatar_shouldReturnUpdatedAvatar() throws Exception {
        Long avatarId = 1L;

        AvatarUpdateDto updateDto = new AvatarUpdateDto();
        updateDto.setAvatarId(avatarId);
        updateDto.setAvatar("newAvatar");

        Avatar domainAvatar = new Avatar();
        domainAvatar.setId(avatarId);
        domainAvatar.setAvatar("newAvatar");

        Avatar updatedAvatar = new Avatar();
        updatedAvatar.setId(avatarId);
        updatedAvatar.setAvatar("newAvatar");

        AvatarResponseDto responseDto = new AvatarResponseDto();
        responseDto.setId(avatarId);
        responseDto.setAvatar("newAvatar");

        when(mapper.toDomain(any(AvatarUpdateDto.class))).thenReturn(domainAvatar);
        when(avatarService.update(eq(avatarId), eq(domainAvatar))).thenReturn(updatedAvatar);
        when(mapper.toResponseDto(updatedAvatar)).thenReturn(responseDto);

        String jsonContent = "{ \"avatarId\": 1, \"avatar\": \"newAvatar\" }";

        mockMvc.perform(put("/api/avatars/{id}", avatarId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonContent))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(avatarId))
                .andExpect(jsonPath("$.avatar").value("newAvatar"));

        verify(mapper).toDomain(any(AvatarUpdateDto.class));
        verify(avatarService).update(avatarId, domainAvatar);
        verify(mapper).toResponseDto(updatedAvatar);
    }
}
