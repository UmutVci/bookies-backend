package com.bookapp.IntegrationTests;

import com.bookapp.backend.application;
import com.example.bookapp.domain.book.BookRepository;
import com.example.bookapp.dto.book.BookCreateRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
public class BookControllerIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookRepository bookRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        bookRepository.deleteAll();

        BookEntity book = new BookEntity();
        book.setTitle("Test Book");
        book.setAuthor("Author A");
        book.setIsbn("1234567890123");
        book.setDescription("Testbuch für Integrationstest");
        book.setLanguage("de");
        book.setStatus("TO_READ");
        book.setPages(200);
        book.setPublisher("TestVerlag");
        book.setYear(2024);
        book.setCreatedBy("testuser");

        bookRepository.save(book);
    }

    @Test
    void testGetAllBooks() throws Exception {
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Test Book")));
    }

    @Test
    void testGetBookByIdFound() throws Exception {
        Long bookId = bookRepository.findAll().get(0).getId();

        mockMvc.perform(get("/api/books/" + bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Test Book")));
    }

    @Test
    void testGetBookByIdNotFound() throws Exception {
        mockMvc.perform(get("/api/books/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateBook() throws Exception {
        BookCreateRequestDTO dto = new BookCreateRequestDTO();
        dto.setTitle("Integration Test Book");
        dto.setAuthor("Integration Author");
        dto.setIsbn("9999999999999"); // neue ISBN → kein 409

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("Integration Test Book")))
                .andExpect(jsonPath("$.author", is("Integration Author")));
    }
}
