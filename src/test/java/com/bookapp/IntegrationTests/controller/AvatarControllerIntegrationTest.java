package com.bookapp.IntegrationTests.controller;

import com.bookapp.backend.domain.model.user.Avatar;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IAvatarRepository;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AvatarControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private IAvatarRepository avatarRepository;

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static Long createdAvatarId;
    private static String authToken;

    @BeforeAll
    static void setup(@Autowired MockMvc mockMvc,
                      @Autowired ObjectMapper objectMapper,
                      @Autowired IUserRepository userRepository,
                      @Autowired IAvatarRepository avatarRepository,
                      @Autowired PasswordEncoder passwordEncoder) throws Exception {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@bookapp.com");
        user.setPassword(passwordEncoder.encode("Test1234!"));
        userRepository.save(user);

        // 2. Login und Token holen
        String loginRequest = """
        {
            "username": "testuser",
            "password": "Test1234!"
        }
        """;

        String response = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginRequest))
                .andReturn()
                .getResponse()
                .getContentAsString();

        authToken = objectMapper.readTree(response).get("token").asText();

        // 3. Test-Avatar erstellen und speichern
        Avatar avatar = new Avatar("http://test-avatar.jpg");
        Avatar savedAvatar = avatarRepository.save(avatar);
        createdAvatarId = savedAvatar.getId();
    }

    @Test
    @Order(1)
    @DisplayName("GET /api/avatars/{id} - Erfolgreich mit Authentifizierung")
    void getAvatarById_shouldReturn200() throws Exception {
        mockMvc.perform(get("/api/avatars/" + createdAvatarId)
                        .header("Authorization", "Bearer " + authToken)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(createdAvatarId))
                .andExpect(jsonPath("$.avatar").value("http://test-avatar.jpg"));
    }

    @Test
    @Order(2)
    @DisplayName("GET /api/avatars/{id} - Unauthentifizierter Zugriff")
    void getAvatarById_unauthenticated_shouldReturn401() throws Exception {
        mockMvc.perform(get("/api/avatars/" + createdAvatarId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }
    @Test
    @Order(3)
    @DisplayName("GET /api/avatars/{id} - Nicht existierender Avatar")
    void getAvatarById_notFound_shouldReturn404() throws Exception {
        Long nonExistentId = 999L;
        mockMvc.perform(get("/api/avatars/" + nonExistentId)
                        .header("Authorization", "Bearer " + authToken)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

}