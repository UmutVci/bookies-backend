package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.list.ListCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.list.ListResponseDTO;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;
import com.bookapp.backend.domain.model.list.List;


@Component
public class ListWebMapper {

    public List toDomain(ListCreateRequestDTO dto) {
        return new List(
                dto.getId(),
                new User(dto.getUserId()),
                dto.getName()
        );
    }

    public ListResponseDTO toResponseDto(List entity) {
        ListResponseDTO dto = new ListResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setName(entity.getName());
        dto.setUserId(entity.getUser().getId());
        dto.setOwnerUsername(entity.getUser().getUsername());
        return dto;
    }
}
