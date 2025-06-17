package com.bookapp.UseCaseTests;
import com.bookapp.backend.application.service.FollowerUseCases;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IFollowerRepository;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FollowerUseCasesTest {

    private IFollowerRepository followerRepository;
    private IUserRepository userRepository;
    private FollowerUseCases followerUseCases;

    private Follower follower;
    private FollowerId followerId;
    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        followerRepository = mock(IFollowerRepository.class);
        userRepository = mock(IUserRepository.class);
        followerUseCases = new FollowerUseCases(followerRepository, userRepository);

        user1 = new User();
        user1.setId(1L);

        user2 = new User();
        user2.setId(2L);

        followerId = new FollowerId(user1.getId(), user2.getId());

        follower = new Follower();
        follower.setFollower(user1);
        follower.setFollowed(user2);
    }

    @Test
    void testGetAll() {
        when(followerRepository.findAll()).thenReturn(List.of(follower));

        List<Follower> result = followerUseCases.getAll();

        assertEquals(1, result.size());
        verify(followerRepository).findAll();
    }

    @Test
    void testGetByIdExists() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.of(follower));

        Optional<Follower> result = followerUseCases.getById(followerId);

        assertTrue(result.isPresent());
        assertEquals(user1.getId(), result.get().getFollower().getId());
        assertEquals(user2.getId(), result.get().getFollowed().getId());
    }

    @Test
    void testGetByIdNotFound() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> followerUseCases.getById(followerId));
    }

    @Test
    void testCreateSuccess() {
        when(userRepository.findById(user1.getId())).thenReturn(Optional.of(user1));
        when(userRepository.findById(user2.getId())).thenReturn(Optional.of(user2));
        when(followerRepository.save(follower)).thenReturn(follower);

        Follower result = followerUseCases.create(follower);

        assertNotNull(result);
        assertEquals(user1.getId(), result.getFollower().getId());
        verify(followerRepository).save(follower);
    }

    @Test
    void testCreateFailsFollowerNotFound() {
        when(userRepository.findById(user1.getId())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> followerUseCases.create(follower));
    }

    @Test
    void testCreateFailsFollowedNotFound() {
        when(userRepository.findById(user1.getId())).thenReturn(Optional.of(user1));
        when(userRepository.findById(user2.getId())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> followerUseCases.create(follower));
    }

    @Test
    void testDeleteSuccess() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.of(follower));
        doNothing().when(followerRepository).deleteById(followerId);

        followerUseCases.delete(followerId);

        verify(followerRepository).deleteById(followerId);
    }

    @Test
    void testDeleteFails() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> followerUseCases.delete(followerId));
    }

    @Test
    void testUpdateSuccess() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.of(follower));
        when(userRepository.findById(user1.getId())).thenReturn(Optional.of(user1));
        when(userRepository.findById(user2.getId())).thenReturn(Optional.of(user2));
        when(followerRepository.update(follower, followerId)).thenReturn(follower);

        Follower result = followerUseCases.update(followerId, follower);

        assertNotNull(result);
        assertEquals(user1.getId(), result.getFollower().getId());
        verify(followerRepository).update(follower, followerId);
    }

    @Test
    void testUpdateFailsFollowerNotFound() {
        when(followerRepository.findById(followerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> followerUseCases.update(followerId, follower));
    }
}
