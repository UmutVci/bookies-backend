package com.bookapp.IntegrationTests.service;

import com.bookapp.backend.domain.model.id.UserAvatarId;
import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.model.user.UserAvatar;
import com.bookapp.backend.domain.ports.in.IUserAvatarService;
import com.bookapp.backend.domain.ports.out.IAvatarRepository;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import com.bookapp.backend.domain.ports.out.IUserAvatarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class UserAvatarServiceIntegrationTest {

    @Autowired
    private IUserAvatarService userAvatarService;

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IAvatarRepository avatarRepository;

    @Autowired
    private IUserAvatarRepository userAvatarRepository;

    private User testUser;
    private Avatar testAvatar;
    private UserAvatar testUserAvatar;

    @BeforeEach
    void setUp() {
        testUser = new User("testuser", "test@example.com", "password", null);
        testUser = userRepository.save(testUser);

        testAvatar = new Avatar("http://example.com/avatar.jpg");
        testAvatar = avatarRepository.save(testAvatar);

        testUserAvatar = new UserAvatar();
        testUserAvatar.setId(new UserAvatarId(testUser.getId(), testAvatar.getId()));
        testUserAvatar.setUser(testUser);
        testUserAvatar.setAvatar(testAvatar);
        testUserAvatar = userAvatarRepository.save(testUserAvatar); // Direktes Speichern über Repository
    }

    @Test
    public void testCreateAndGetUserAvatar() {
        assertNotNull(testUserAvatar.getId());

        UserAvatar found = userAvatarService.getById(testUserAvatar.getId()).orElseThrow();
        assertThat(found.getAvatar().getAvatar()).isEqualTo("http://example.com/avatar.jpg");
    }

    @Test
    public void testFindByUserId() {
        UserAvatar found = userAvatarService.findByUserId(testUser.getId());

        assertNotNull(found, "UserAvatar sollte gefunden werden");
        assertThat(found.getUser().getId()).isEqualTo(testUser.getId());
        assertThat(found.getAvatar().getAvatar())
                .isEqualTo("http://example.com/avatar.jpg");
    }
    @Test
    @Transactional
    public void testUpdateUserAvatar() {
        Long newAvatarId = 6L;

        UserAvatar updatedUserAvatar = new UserAvatar();
        updatedUserAvatar.setId(new UserAvatarId(testUser.getId(), newAvatarId));
        updatedUserAvatar.setUser(testUser);
        updatedUserAvatar.setAvatar(new Avatar(newAvatarId));

        UserAvatar result = userAvatarService.update(testUserAvatar.getId(), updatedUserAvatar);

        assertThat(result.getId().getAvatarId()).isEqualTo(newAvatarId);
        assertThat(result.getAvatar().getId()).isEqualTo(newAvatarId);

        UserAvatar freshLookup = userAvatarService.getById(testUserAvatar.getId()).orElseThrow();
        assertThat(freshLookup.getId().getAvatarId()).isEqualTo(newAvatarId);
        assertThat(freshLookup.getAvatar().getId()).isEqualTo(newAvatarId);
    }
    @Test
    public void testDeleteUserAvatar() {
        userAvatarService.delete(testUserAvatar.getId());

        Optional<UserAvatar> deleted = userAvatarRepository.findById(testUserAvatar.getId());
        assertThat(deleted).isEmpty();
    }

    @Test
    public void testEntityNotFound() {
        Long nonExistentUserId = 999L;

        Exception exception = assertThrows(Exception.class, () -> {
            userAvatarService.findByUserId(nonExistentUserId);
        });

        assertTrue(exception.getMessage().contains("not found") ||
                exception.getMessage().contains("was not found"));
    }

    @Test
    public void testUserAvatarValidation() {
        assertThrows(Exception.class, () -> {
            UserAvatar invalid = new UserAvatar();
            invalid.setUser(null);
            userAvatarService.create(invalid);
        });
    }
}