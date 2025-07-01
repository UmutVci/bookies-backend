package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.ListFollowCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.follow.ListFollowResponseDTO;
import com.bookapp.backend.domain.model.id.ListFollowId;
import com.bookapp.backend.domain.model.listfollow.ListFollow;

import org.springframework.stereotype.Component;
@Component
public class ListFollowWebMapper {

    public ListFollow toDomain(ListFollowCreateRequestDTO dto) {
        ListFollow listFollow = new ListFollow();
        listFollow.setId(new ListFollowId(dto.getUserId(), dto.getListId()));
        return listFollow;
    }

    public ListFollowResponseDTO toResponseDto(ListFollow entity) {
        ListFollowResponseDTO dto = new ListFollowResponseDTO();
        dto.setUserId(entity.getId().getUserId());
        dto.setListId(entity.getId().getListId());
        return dto;
    }
}

