package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.LikedBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.LikedBookResponseDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class LikedBookWebMapper {

    public LikedBook toDomain(LikedBookRequestDTO dto) {
        return new LikedBook(
                dto.getId(),
                new User(dto.getUserId()),
                new Book(dto.getBookId())
        );
    }

    public LikedBookResponseDTO toResponseDto(LikedBook entity) {
        LikedBookResponseDTO dto = new LikedBookResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUserId(entity.getUser().getId());
        dto.setBookId(entity.getBook().getId());
        return dto;
    }
}
