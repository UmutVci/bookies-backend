package com.bookapp.IntegrationTests.controller;

import com.bookapp.backend.adapter.in.web.dto.request.status.BooksStatusRequestDTO;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.IBookService;
import com.bookapp.backend.domain.ports.in.IStatusService;
import com.bookapp.backend.domain.ports.in.IUserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class BooksStatusControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private IBookService bookService;

    @Autowired
    private IUserService userService;

    @Autowired
    private IStatusService statusService;

    private Long userId;
    private Long bookId;
    private Long readListStatusId;

    @BeforeEach
    void setUp() {
        // Create and save test user
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPassword("Test1234!");
        user.setBirthdayDate(LocalDate.now());
        User savedUser = userService.create(user);
        userId = savedUser.getId();

        // Create and save test book
        Book book = new Book(
                "Test Book", "1234567890", "Test Author",
                "Test Description", "cover.jpg", 200,
                "Test Publisher", 2023, "Fiction", "English"
        );
        Book savedBook = bookService.create(book);
        bookId = savedBook.getId();

        // Create and save status
        Status readListStatus = new Status();
        readListStatus.setStatus("READ_LIST");
        Status savedStatus = statusService.create(readListStatus);
        readListStatusId = savedStatus.getId();
    }

    @Test
    @WithMockUser(username = "testuser")
    void addBookToReadList_shouldReturn201() throws Exception {
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(bookId);
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read-list/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(username = "testuser")
    void addBookToReadList_withInvalidBookId_shouldReturn400() throws Exception {
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(999L); // Invalid book ID
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read-list/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(username = "testuser")
    void addBookToReadBooks_shouldReturn201() throws Exception {
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(bookId);
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(username = "testuser")
    void removeBookFromReadList_shouldReturn204() throws Exception {
        // First add to read-list
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(bookId);
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read-list/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        mockMvc.perform(delete("/api/books-status/read-list/user/{userId}/book/{bookId}", userId, bookId))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(username = "testuser")
    void removeNonExistentBookFromReadList_shouldReturn404() throws Exception {
        mockMvc.perform(delete("/api/books-status/read-list/user/{userId}/book/{bookId}", userId, 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "testuser")
    void getReadListByUserId_shouldReturn200() throws Exception {
        // First add to read-list
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(bookId);
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read-list/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        mockMvc.perform(get("/api/books-status/read-list/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookId))
                .andExpect(jsonPath("$[0].title").value("Test Book"));
    }

    @Test
    @WithMockUser(username = "testuser")
    void getEmptyReadList_shouldReturnEmptyList() throws Exception {
        mockMvc.perform(get("/api/books-status/read-list/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    @WithMockUser(username = "testuser")
    void getReadBooksByUserId_shouldReturn200() throws Exception {
        // First add to read books
        BooksStatusRequestDTO request = new BooksStatusRequestDTO();
        request.setBookId(bookId);
        request.setUserId(userId);
        request.setStatusId(readListStatusId);

        mockMvc.perform(post("/api/books-status/read")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        mockMvc.perform(get("/api/books-status/read/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookId));
    }

    @Test
    void unauthorizedAccess_shouldReturn401() throws Exception {
        mockMvc.perform(get("/api/books-status/read-list/{userId}", userId))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "otheruser")
    void accessOtherUsersData_shouldReturn403() throws Exception {
        mockMvc.perform(get("/api/books-status/read-list/{userId}", userId))
                .andExpect(status().isForbidden());
    }
}