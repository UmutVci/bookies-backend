package com.bookapp.UseCaseTests;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import com.bookapp.backend.application.service.AuthorUseCases;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorUseCasesTest {

    @Mock
    private IAuthorRepository authorRepository;

    @InjectMocks
    private AuthorUseCases authorUseCases;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author();
        author.setId(1L);
        author.setName("Test Author");
        author.setDescription("Description");
    }

    @Test
    void testGetAll() {
        when(authorRepository.findAll()).thenReturn(List.of(author));

        List<Author> result = authorUseCases.getAll();

        assertEquals(1, result.size());
        verify(authorRepository).findAll();
    }

    @Test
    void testGetByIdSuccess() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Optional<Author> result = authorUseCases.getById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Author", result.get().getName());
        verify(authorRepository).findById(1L);
    }

    @Test
    void testGetByIdThrowsException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> authorUseCases.getById(99L));
        verify(authorRepository).findById(99L);
    }

    @Test
    void testCreate() {
        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorUseCases.create(author);

        assertEquals("Test Author", result.getName());
        verify(authorRepository).save(author);
    }

    @Test
    void testDeleteSuccess() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        authorUseCases.delete(1L);

        verify(authorRepository).deleteById(1L);
    }

    @Test
    void testDeleteThrowsException() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> authorUseCases.delete(1L));
    }

    @Test
    void testUpdateSuccess() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.update(author, 1L)).thenReturn(author);

        Author result = authorUseCases.update(1L, author);

        assertEquals("Test Author", result.getName());
        verify(authorRepository).update(author, 1L);
    }

    @Test
    void testUpdateThrowsException() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> authorUseCases.update(1L, author));
        verify(authorRepository, never()).update(any(), anyLong());
    }

    @Test
    void testSearchAuthor() {
        Page<Author> mockPage = new PageImpl<>(List.of(author));
        Pageable pageable = PageRequest.of(0, 10);

        when(authorRepository.searchAuthor("Test", pageable)).thenReturn(mockPage);

        Page<Author> result = authorUseCases.searchAuthor("Test", 0, 10);

        assertEquals(1, result.getTotalElements());
        verify(authorRepository).searchAuthor("Test", pageable);
    }
}
