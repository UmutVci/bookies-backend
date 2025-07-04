package com.bookapp.ControllerTests;

import com.bookapp.backend.adapter.in.web.controller.UserController;
import com.bookapp.backend.application.service.UserUseCases;
import com.bookapp.backend.domain.model.user.User;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.*;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UserControllerTest {

    @InjectMocks
    private UserController userController;

    @Mock
    private UserUseCases userUseCases;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();

        // SecurityContext mocken, wenn nötig
        Authentication auth = mock(Authentication.class);
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    private User createTestUser(Long id) {
        return User.builder()
                .id(id)
                .username("user" + id)
                .email("user" + id + "@example.com")
                .password("password")
                .birthdayDate(LocalDate.of(1990, 1, 1))
                .build();
    }

    @Test
    void getAllUsers_shouldReturnUserList() throws Exception {
        List<User> users = List.of(createTestUser(1L), createTestUser(2L));
        when(userUseCases.getAll()).thenReturn(users);

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(users.size())))
                .andExpect(jsonPath("$[0].username", is("user1")));

        verify(userUseCases, times(1)).getAll();
    }

    @Test
    void getUserById_existingId_shouldReturnUser() throws Exception {
        User user = createTestUser(1L);
        when(userUseCases.getById(1L)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", is("user1")));

        verify(userUseCases, times(1)).getById(1L);
    }

    @Test
    void getUserById_notFound_shouldReturn404() throws Exception {
        when(userUseCases.getById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/users/999"))
                .andExpect(status().isNotFound());

        verify(userUseCases, times(1)).getById(999L);
    }

    @Test
    void createUser_shouldReturnCreatedUser() throws Exception {
        User userToCreate = createTestUser(null);
        User savedUser = createTestUser(1L);

        when(userUseCases.create(Mockito.any(User.class)
        )).thenReturn(savedUser);

        String userJson = """
                {
                    "username": "newuser",
                    "email": "newuser@example.com",
                    "password": "secret",
                    "birthdayDate": "1990-01-01"
                }
                """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.username", is("user1")));

        verify(userUseCases, times(1)).create(Mockito.any(User.class)
        );
    }

    @Test
    void deleteUser_ownUser_shouldReturnNoContent() throws Exception {
        // Mock Authentication principal with user id 1L
        User principal = createTestUser(1L);
        Authentication auth = mock(Authentication.class);
        when(auth.getPrincipal()).thenReturn(principal);
        SecurityContextHolder.getContext().setAuthentication(auth);

        doNothing().when(userUseCases).delete(1L);

        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isNoContent());

        verify(userUseCases, times(1)).delete(1L);
    }

    @Test
    void deleteUser_otherUser_shouldThrowAccessDenied() throws Exception {
        User principal = createTestUser(1L);
        Authentication auth = mock(Authentication.class);
        when(auth.getPrincipal()).thenReturn(principal);
        SecurityContextHolder.getContext().setAuthentication(auth);

        doThrow(new AccessDeniedException("You are not allowed to modify this user."))
                .when(userUseCases).delete(2L);

        mockMvc.perform(delete("/users/2"))
                .andExpect(status().isForbidden());

        verify(userUseCases, times(1)).delete(2L);
    }

    @Test
    void updateUser_ownUser_shouldReturnUpdatedUser() throws Exception {
        User principal = createTestUser(1L);
        Authentication auth = mock(Authentication.class);
        when(auth.getPrincipal()).thenReturn(principal);
        SecurityContextHolder.getContext().setAuthentication(auth);

        User updatedUser = createTestUser(1L);
        updatedUser.setUsername("updatedUser");

        when(userUseCases.update(eq(1L), Mockito.any(User.class)
        )).thenReturn(updatedUser);

        String userJson = """
                {
                    "username": "updatedUser",
                    "email": "user1@example.com",
                    "password": "newpass",
                    "birthdayDate": "1990-01-01"
                }
                """;

        mockMvc.perform(put("/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", is("updatedUser")));

        verify(userUseCases, times(1)).update(eq(1L), Mockito.any(User.class)
        );
    }

    @Test
    void searchUser_shouldReturnPagedUsers() throws Exception {
        User user = createTestUser(1L);
        Page<User> page = new PageImpl<>(List.of(user));
        when(userUseCases.searchUser(eq("user"), Matchers.any(User.class)

        )).thenReturn(page);

        mockMvc.perform(get("/users/search")
                        .param("username", "user")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].username", is("user1")));

        verify(userUseCases, times(1)).searchUser(eq("user"), any(Pageable.class));
    }
}
