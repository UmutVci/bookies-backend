package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.book.*;
import com.bookapp.backend.adapter.in.web.dto.response.author.AuthorShortResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookShortResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.status.StatusShortResponseDTO;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.model.book.Book;
import org.springframework.stereotype.Component;

@Component
public class BookWebMapper {

    public BookShortResponseDTO toShortDto(Book book) {
        BookShortResponseDTO dto = new BookShortResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        return dto;
    }


    public Book toDomain(BookCreateRequestDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setIsbn(dto.getIsbn());
        book.setAuthor(new Author(dto.getAuthorId()));
        book.setDescription(dto.getDescription());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setPageCount(dto.getPageCount());
        book.setPublisher(dto.getPublisher());
        book.setPublishedYear(dto.getPublishedYear());
        return book;
    }

    public Book toDomain(BookUpdateRequestDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setIsbn(dto.getIsbn());
        book.setDescription(dto.getDescription());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setPageCount(dto.getPageCount());
        book.setPublisher(dto.getPublisher());
        book.setPublishedYear(dto.getPublishedYear());
        book.setAuthor(new Author(dto.getAuthorId()));
        return book;
    }

    public BookResponseDTO toResponseDto(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        dto.setDescription(book.getDescription());
        dto.setCoverImageUrl(book.getCoverImageUrl());
        dto.setPageCount(book.getPageCount());
        dto.setPublisher(book.getPublisher());
        dto.setPublishedYear(book.getPublishedYear());

        AuthorShortResponseDTO authorDto = new AuthorShortResponseDTO();
        authorDto.setId(book.getAuthor().getId());
        authorDto.setName(book.getAuthor().getName());
        dto.setAuthor(authorDto);

        StatusShortResponseDTO statusDto = new StatusShortResponseDTO();
        statusDto.setId(book.getStatus().getId());
        statusDto.setStatus(book.getStatus().getStatus());
        dto.setStatus(statusDto);

        return dto;
    }
}