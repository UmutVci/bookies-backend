package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.LikedBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookShortResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.LikedBookResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.user.UserShortResponseDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.stereotype.Component;

@Component
public class LikedBookWebMapper {

    public LikedBook toDomain(LikedBookRequestDTO dto) {
        LikedBook likedBook = new LikedBook();
        likedBook.setUser(new User(dto.getUserId()));
        likedBook.setBook(new Book(dto.getBookId()));
        return likedBook;
    }

    public LikedBookResponseDTO toResponseDto(LikedBook entity) {
        LikedBookResponseDTO dto = new LikedBookResponseDTO();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        BookShortResponseDTO bookDto = new BookShortResponseDTO();
        bookDto.setId(entity.getBook().getId());
        bookDto.setTitle(entity.getBook().getTitle());

        UserShortResponseDTO userDto = new UserShortResponseDTO();
        userDto.setId(entity.getUser().getId());
        userDto.setUsername(entity.getUser().getUsername());

        dto.setBook(bookDto);
        dto.setUser(userDto);
        return dto;
    }
}
