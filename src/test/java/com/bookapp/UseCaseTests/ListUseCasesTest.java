package com.bookapp.UseCaseTests;
import com.bookapp.backend.application.service.ListUseCases;
import com.bookapp.backend.domain.model.list.List;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IListRepository;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ListUseCasesTest {

    private IListRepository listRepository;
    private IUserRepository userRepository;
    private ListUseCases listUseCases;

    @BeforeEach
    void setup() {
        listRepository = mock(IListRepository.class);
        userRepository = mock(IUserRepository.class);
        listUseCases = new ListUseCases(listRepository, userRepository);
    }

    @Test
    void testGetAll() {
        List l1 = new List();
        List l2 = new List();
        List l3 = new List();
        List l4 = new List();
        List l5 = new List();

        when(listRepository.findAll()).thenReturn(List.of(l1,l2,l3,l4,l5));

        java.util.List<com.bookapp.backend.domain.model.list.List> result = listUseCases.getAll();

        assertEquals(5, result.size());
        verify(listRepository).findAll();
    }

    @Test
    void testGetByIdFound() {
        List list = new List();
        when(listRepository.findById(1L)).thenReturn(Optional.of(list));

        Optional<List> result = listUseCases.getById(1L);

        assertTrue(result.isPresent());
        assertSame(list, result.get());
        verify(listRepository).findById(1L);
    }

    @Test
    void testGetByIdNotFoundThrows() {
        when(listRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> {
            listUseCases.getById(1L);
        });

        assertEquals("List with id 1 was not found", ex.getMessage());
    }

    @Test
    void testCreateSuccess() {
        User user = new User();
        user.setId(1L);

        List list = new List();
        list.setUser(user);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(listRepository.save(list)).thenReturn(list);

        List result = listUseCases.create(list);

        assertSame(list, result);
        verify(userRepository).findById(1L);
        verify(listRepository).save(list);
    }

    @Test
    void testCreateUserNotFoundThrows() {
        User user = new User();
        user.setId(1L);

        List list = new List();
        list.setUser(user);

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> {
            listUseCases.create(list);
        });

        assertEquals("User with id 1 was not found", ex.getMessage());
    }

    @Test
    void testDeleteSuccess() {
        when(listRepository.findById(1L)).thenReturn(Optional.of(new List()));

        listUseCases.delete(1L);

        verify(listRepository).deleteById(1L);
    }

    @Test
    void testDeleteListNotFoundThrows() {
        when(listRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> {
            listUseCases.delete(1L);
        });

        assertEquals("List with id 1 was not found", ex.getMessage());
    }

    @Test
    void testUpdateSuccess() {
        User user = new User();
        user.setId(2L);

        List list = new List();
        list.setUser(user);

        when(listRepository.findById(1L)).thenReturn(Optional.of(new List()));
        when(userRepository.findById(2L)).thenReturn(Optional.of(user));
        when(listRepository.update(list, 1L)).thenReturn(list);

        List result = listUseCases.update(1L, list);

        assertSame(list, result);
        verify(listRepository).update(list, 1L);
    }

    @Test
    void testUpdateListNotFoundThrows() {
        when(listRepository.findById(1L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> {
            listUseCases.update(1L, new List());
        });

        assertEquals("List with id 1 was not found", ex.getMessage());
    }

    @Test
    void testUpdateUserNotFoundThrows() {
        User user = new User();
        user.setId(2L);

        List list = new List();
        list.setUser(user);

        when(listRepository.findById(1L)).thenReturn(Optional.of(new List()));
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> {
            listUseCases.update(1L, list);
        });

        assertEquals("User with id 2 was not found", ex.getMessage());
    }
}
