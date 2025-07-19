package com.bookapp.WebMapperTests;

import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;
import com.bookapp.backend.adapter.in.web.mapper.AvatarWebMapper;
import com.bookapp.backend.domain.model.user.Avatar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AvatarWebMapperTest {

    private AvatarWebMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new AvatarWebMapper();
    }

    @Test
    void toDomain_shouldMapFieldsCorrectly() {
        AvatarUpdateDto dto = new AvatarUpdateDto();
        dto.setUserId(42L);
        dto.setAvatar(5L);

        Avatar avatar = mapper.toDomain(dto);

        assertThat(avatar).isNotNull();
        assertThat(avatar.getUserId()).isEqualTo(42L);
        assertThat(avatar.getAvatar()).isEqualTo(5);
        assertThat(avatar.getUser()).isNotNull();
        assertThat(avatar.getUser().getId()).isEqualTo(42L);
    }

    @Test
    void toResponseDto_shouldMapFieldsCorrectly() {
        Avatar avatar = new Avatar();
        avatar.setUserId(10L);
        avatar.setAvatar(7L);

        AvatarResponseDto dto = mapper.toResponseDto(avatar);

        assertThat(dto).isNotNull();
        assertThat(dto.getUserId()).isEqualTo(10L);
        assertThat(dto.getAvatar()).isEqualTo(7);
    }
}
