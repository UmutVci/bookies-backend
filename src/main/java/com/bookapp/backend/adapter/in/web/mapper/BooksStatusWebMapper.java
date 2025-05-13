package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.BooksStatusRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.BooksStatusResponseDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.status.BooksStatus;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.model.user.User;
import lombok.Lombok;
import org.springframework.stereotype.Component;

@Component
public class BooksStatusWebMapper {

    public BooksStatus toDomain(BooksStatusRequestDTO dto) {
        return new BooksStatus(
                dto.getId(),
                new User(dto.getUserId()),
                new Book(dto.getBookId()),
                new Status(dto.getStatusId())
        );
    }

    public BooksStatusResponseDTO toResponseDto(BooksStatus bs) {
        BooksStatusResponseDTO dto = new BooksStatusResponseDTO();
        dto.setUserId(bs.getUser().getId());
        dto.setBookId(bs.getBook().getId());
        dto.setStatusName(bs.getStatus().getName());
        return dto;
    }
}
