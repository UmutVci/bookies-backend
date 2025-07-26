package com.bookapp.IntegrationTests.controller;

import com.bookapp.backend.adapter.in.web.dto.request.user.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.book.BookCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.comment.CommentCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.user.UserRegisterRequestDTO;
import com.bookapp.backend.domain.model.user.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WithMockUser(username = "testuser", roles = {"USER"})
@SpringBootTest
@AutoConfigureMockMvc(addFilters = true)
class CommentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String jwtToken;
    private Long bookId;

    @BeforeEach
    void setup() throws Exception {
        UserRegisterRequestDTO registerDTO = new UserRegisterRequestDTO();
        registerDTO.setUsername("testuser");
        registerDTO.setEmail("test@example.com");
        registerDTO.setPassword("password123");

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerDTO)))
                .andExpect(status().isCreated());

        UserLoginRequestDTO loginDTO = new UserLoginRequestDTO();
        loginDTO.setUsername("testuser");
        loginDTO.setPassword("password123");

        MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginDTO)))
                .andExpect(status().isOk())
                .andReturn();

        String loginResponse = loginResult.getResponse().getContentAsString();
        jwtToken = objectMapper.readTree(loginResponse).get("token").asText();

        BookCreateRequestDTO bookDTO = new BookCreateRequestDTO();
        bookDTO.setTitle("Test Book");
        bookDTO.setIsbn("1234567890123");
        bookDTO.setAuthor("anan");
        bookDTO.setDescription("Test book description");

        MvcResult bookResult = mockMvc.perform(post("/api/books")
                        .header("Authorization", "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(bookDTO)))
                .andExpect(status().isCreated())
                .andReturn();

        String bookResponse = bookResult.getResponse().getContentAsString();
        bookId = objectMapper.readTree(bookResponse).get("id").asLong();
    }

    @Test
    void shouldCreateAndFetchCommentForBook() throws Exception {
        CommentCreateRequestDTO commentDTO = new CommentCreateRequestDTO();
        commentDTO.setBookId(bookId);
        commentDTO.setComment("Harika kitap!");
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");

        Authentication auth = new UsernamePasswordAuthenticationToken(
                mockUser, null, List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );

        mockMvc.perform(post("/api/comments")
                        .header("Authorization", "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commentDTO)))
                .andExpect(status().isCreated());

        // Yorumları kontrol et
        mockMvc.perform(get("/api/comments/book/" + bookId)
                        .principal(auth)  // İşte burada custom user'ı veriyoruz
                        .header("Authorization", "Bearer " + jwtToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.commentResponseDTOList[0].text").value("Harika kitap!"));
    }
}
