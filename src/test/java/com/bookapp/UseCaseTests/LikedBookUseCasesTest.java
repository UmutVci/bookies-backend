package com.bookapp.UseCaseTests;

import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.ports.out.ILikedBookRepository;
import com.bookapp.backend.application.service.LikedBookUseCases;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LikedBookUseCasesTest {

    private ILikedBookRepository likedBookRepository;
    private LikedBookUseCases likedBookUseCases;

    @BeforeEach
    void setUp() {
        likedBookRepository = mock(ILikedBookRepository.class);
        likedBookUseCases = new LikedBookUseCases(likedBookRepository);
    }

    @Test
    void testGetAll() {
        LikedBook likedBook = new LikedBook();
        when(likedBookRepository.findAll()).thenReturn(List.of(likedBook));

        List<LikedBook> result = likedBookUseCases.getAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(likedBookRepository, times(1)).findAll();
    }

    @Test
    void testGetByIdFound() {
        LikedBookId id = new LikedBookId();
        LikedBook likedBook = new LikedBook();
        when(likedBookRepository.findById(id)).thenReturn(Optional.of(likedBook));

        Optional<LikedBook> result = likedBookUseCases.getById(id);

        assertTrue(result.isPresent());
        assertEquals(likedBook, result.get());
        verify(likedBookRepository, times(1)).findById(id);
    }

    @Test
    void testGetByIdNotFound() {
        LikedBookId id = new LikedBookId();
        when(likedBookRepository.findById(id)).thenReturn(Optional.empty());

        Optional<LikedBook> result = likedBookUseCases.getById(id);

        assertFalse(result.isPresent());
        verify(likedBookRepository, times(1)).findById(id);
    }

    @Test
    void testCreate() {
        LikedBook likedBook = new LikedBook();
        when(likedBookRepository.save(likedBook)).thenReturn(likedBook);

        LikedBook result = likedBookUseCases.create(likedBook);

        assertNotNull(result);
        assertEquals(likedBook, result);
        verify(likedBookRepository, times(1)).save(likedBook);
    }

    @Test
    void testDelete() {
        LikedBookId id = new LikedBookId();

        doNothing().when(likedBookRepository).deleteById(id);

        likedBookUseCases.delete(id);

        verify(likedBookRepository, times(1)).deleteById(id);
    }

    @Test
    void testUpdateThrows() {
        LikedBookId id = new LikedBookId();
        LikedBook likedBook = new LikedBook();

        UnsupportedOperationException exception = assertThrows(UnsupportedOperationException.class, () -> {
            likedBookUseCases.update(id, likedBook);
        });

        assertEquals("LikedBook kann nicht aktualisiert werden.", exception.getMessage());
    }
}
