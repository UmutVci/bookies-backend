package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarRequestDto;
import com.bookapp.backend.adapter.in.web.dto.request.avatar.AvatarUpdateDto;
import com.bookapp.backend.adapter.in.web.dto.response.avatar.AvatarResponseDto;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class AvatarWebMapper {

    public Avatar toDomain(AvatarUpdateDto dto) {
        Avatar avatar = new Avatar();
        avatar.setAvatar(dto.getAvatar());
        avatar.setUser(new User(dto.getUserId()));
        avatar.setUserId(dto.getUserId());
        return avatar;
    }

    public AvatarResponseDto toResponseDto(Avatar avatar) {
        AvatarResponseDto dto = new AvatarResponseDto();
        dto.setAvatar(avatar.getAvatar());
        dto.setUserId(avatar.getUserId());
        return dto;
    }
}

