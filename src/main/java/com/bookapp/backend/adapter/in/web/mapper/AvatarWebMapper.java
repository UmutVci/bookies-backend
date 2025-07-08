package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarRequestDto;
import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class AvatarWebMapper {

    public Avatar toDomain(AvatarRequestDto dto) {
        Avatar avatar = new Avatar();
        User user = new User();
        user.setId(dto.getUserId());
        avatar.setUser(user);
        return avatar;
    }

    public Avatar toDomain(AvatarUpdateDto dto) {
        Avatar avatar = new Avatar();
        avatar.setId(dto.getAvatarId());

        User user = new User();
        user.setId(dto.getUserId());
        avatar.setUser(user);

        avatar.setAvatar(dto.getAvatar());

        return avatar;
    }

    public AvatarResponseDto toResponseDto(Avatar avatar) {
        AvatarResponseDto dto = new AvatarResponseDto();
        dto.setAvatarId(avatar.getId());
        dto.setUserId(avatar.getUser().getId());
        dto.setAvatar(avatar.getAvatar());
        return dto;
    }
}

