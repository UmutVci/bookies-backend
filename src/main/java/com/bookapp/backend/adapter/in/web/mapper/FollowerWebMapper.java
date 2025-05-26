package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.FollowerRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.follow.FollowerResponseDTO;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class FollowerWebMapper {

    public Follower toDomain(FollowerRequestDTO dto) {
        return new Follower(
                dto.getId(),
                new User(dto.getFollowerId()),
                new User(dto.getFollowedId())
        );
    }

    public FollowerResponseDTO toResponseDto(Follower entity) {
        FollowerResponseDTO dto = new FollowerResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setFollowerId(entity.getFollower().getId());
        dto.setFollowedPersonId(entity.getFollowed().getId());
        return dto;
    }
}

