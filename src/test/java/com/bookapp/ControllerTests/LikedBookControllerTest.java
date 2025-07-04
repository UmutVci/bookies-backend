package com.bookapp.ControllerTests;

import com.bookapp.backend.adapter.in.web.controller.LikedBookController;
import com.bookapp.backend.adapter.in.web.dto.request.follow.LikedBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.LikedBookResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.LikedBookWebMapper;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.ILikedBookService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LikedBookControllerTest {

    private ILikedBookService likedBookService;
    private LikedBookWebMapper likedBookWebMapper;
    private LikedBookController likedBookController;

    @BeforeEach
    void setUp() {
        likedBookService = mock(ILikedBookService.class);
        likedBookWebMapper = new LikedBookWebMapper();
        likedBookController = new LikedBookController(likedBookService, likedBookWebMapper);
    }

    @Test
    void testGetLikedBookById_Found() {
        Long userId = 1L;
        Long bookId = 2L;
        LikedBookId id = new LikedBookId(userId, bookId);

        User user = new User(userId);
        user.setUsername("testuser");
        Book book = new Book(bookId);
        book.setTitle("Test Book");
        LikedBook likedBook = new LikedBook(user, book);
        likedBook.setId(1L);
        likedBook.setCreatedAt(LocalDateTime.now());
        likedBook.setUpdatedAt(LocalDateTime.now());

        when(likedBookService.getById(id)).thenReturn(Optional.of(likedBook));

        ResponseEntity<LikedBookResponseDTO> response = likedBookController.getLikedBookById(userId, bookId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(bookId, response.getBody().getBook().getId());
        assertEquals(userId, response.getBody().getUser().getId());
    }

    @Test
    void testGetLikedBookById_NotFound() {
        Long userId = 1L;
        Long bookId = 2L;
        LikedBookId id = new LikedBookId(userId, bookId);

        when(likedBookService.getById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> likedBookController.getLikedBookById(userId, bookId));
    }

    @Test
    void testCreateLikedBook() {
        Long userId = 1L;
        Long bookId = 2L;

        LikedBookRequestDTO requestDTO = new LikedBookRequestDTO();
        requestDTO.setUserId(userId);
        requestDTO.setBookId(bookId);

        User user = new User(userId);
        user.setUsername("testuser");
        Book book = new Book(bookId);
        book.setTitle("Test Book");

        LikedBook likedBook = new LikedBook(user, book);
        likedBook.setId(100L);
        likedBook.setCreatedAt(LocalDateTime.now());
        likedBook.setUpdatedAt(LocalDateTime.now());

        when(likedBookService.create(any())).thenReturn(likedBook);

        ResponseEntity<LikedBookResponseDTO> response = likedBookController.createLikedBook(requestDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(userId, response.getBody().getUser().getId());
        assertEquals(bookId, response.getBody().getBook().getId());
    }

    @Test
    void testDeleteLikedBookById_Success() {
        Long userId = 1L;
        Long bookId = 2L;
        LikedBookId id = new LikedBookId(userId, bookId);

        when(likedBookService.getById(id)).thenReturn(Optional.of(new LikedBook()));
        doNothing().when(likedBookService).delete(id);

        ResponseEntity<Void> response = likedBookController.deleteLikedBookById(userId, bookId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(likedBookService).delete(id);
    }

    @Test
    void testDeleteLikedBookById_NotFound() {
        Long userId = 1L;
        Long bookId = 2L;
        LikedBookId id = new LikedBookId(userId, bookId);

        when(likedBookService.getById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> likedBookController.deleteLikedBookById(userId, bookId));
    }
}
