package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.status.StatusRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.status.StatusResponseDTO;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class StatusWebMapper {

    public Status toDomain(StatusRequestDTO dto) {
        return new Status(
                dto.getId(),
                dto.getStatusName(),
                new User(dto.getUserId())
        );
    }

    public StatusResponseDTO toResponseDto(Status status) {
        StatusResponseDTO dto = new StatusResponseDTO();
        dto.setId(status.getId());
        dto.setCreatedAt(status.getCreatedAt());
        dto.setUpdatedAt(status.getUpdatedAt());
        dto.setStatus(status.getName());
        dto.setUserId(status.getUser().getId());
        dto.setUsername(status.getUser().getUsername());
        return dto;
    }
}
