package com.bookapp.IntegrationTests.controller;

import com.bookapp.backend.adapter.in.web.dto.request.status.BooksStatusRequestDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.status.BooksStatus;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.IBooksStatusService;
import com.bookapp.backend.domain.ports.in.IBookService;
import com.bookapp.backend.domain.ports.in.IStatusService;
import com.bookapp.backend.domain.ports.in.IUserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class BooksStatusControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private IBooksStatusService booksStatusService;

    @Autowired
    private IBookService bookService;

    @Autowired
    private IUserService userService;

    @Autowired
    private IStatusService statusService;

    private String authToken;
    private Long userId;
    private Long bookId;
    private Long readListStatusId;
    private Long readStatusId;

    @BeforeEach
    void setUp() {
        // Create test user
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("Test1234!");
        user.setEmail("test@example.com");
        User savedUser = userService.create(user);
        userId = savedUser.getId();

        // Generate JWT token for the test user
        authToken = generateTestToken("testuser", userId);

        // Create test book
        Book book = new Book();
        book.setTitle("Test Book");
        book.setIsbn("1234567890");
        Book savedBook = bookService.create(book);
        bookId = savedBook.getId();

        // Create statuses
        Status readListStatus = new Status("READ_LIST");
        Status readStatus = new Status("READ");
        readListStatusId = statusService.create(readListStatus).getId();
        readStatusId = statusService.create(readStatus).getId();
    }

    private String generateTestToken(String username, Long userId) {
        String secret = "test-secret-which-is-very-long-to-pass-validation-requirements";
        long expiration = 86400000; // 24 hours

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("sub", username);

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .compact();
    }

    @Test
    void addBookToReadList_shouldReturn201() throws Exception {
        BooksStatusRequestDTO requestDTO = new BooksStatusRequestDTO();
        requestDTO.setBookId(bookId);
        requestDTO.setUserId(userId);

        mockMvc.perform(post("/api/books-status/read-list/")
                        .header("Authorization", "Bearer " + authToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void addBookToReadBooks_shouldReturn201() throws Exception {
        BooksStatusRequestDTO requestDTO = new BooksStatusRequestDTO();
        requestDTO.setBookId(bookId);
        requestDTO.setUserId(userId);

        mockMvc.perform(post("/api/books-status/read")
                        .header("Authorization", "Bearer " + authToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void addBookToReadList_withInvalidData_shouldReturn400() throws Exception {
        BooksStatusRequestDTO requestDTO = new BooksStatusRequestDTO();
        requestDTO.setBookId(null);
        requestDTO.setUserId(userId);

        mockMvc.perform(post("/api/books-status/read-list/")
                        .header("Authorization", "Bearer " + authToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void removeBookFromReadList_shouldReturn204() throws Exception {
        booksStatusService.create(new BooksStatus(new User(userId), new Book(bookId), new Status(readListStatusId)));

        mockMvc.perform(delete("/api/books-status/read-list/user/{userId}/book/{bookId}", userId, bookId)
                        .header("Authorization", "Bearer " + authToken))
                .andExpect(status().isNoContent());
    }

    @Test
    void getReadListByUserId_shouldReturn200() throws Exception {
        booksStatusService.create(new BooksStatus(new User(userId), new Book(bookId), new Status(readListStatusId)));

        mockMvc.perform(get("/api/books-status/read-list/{userId}", userId)
                        .header("Authorization", "Bearer " + authToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookId));
    }
}