package com.bookapp.IntegrationTests;

import com.bookapp.backend.adapter.in.web.dto.request.book.BookCreateRequestDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private Long createdBookId;

    @BeforeEach
    @WithMockUser(username = "testuser", roles = {"USER"})
    void setup() throws Exception {
        BookCreateRequestDTO dto = new BookCreateRequestDTO();
        dto.setTitle("Test Book");
        dto.setIsbn("9781234567897");
        dto.setAuthor("Integration Test Author");
        dto.setDescription("A test book");
        dto.setCoverImageUrl("http://example.com/cover.jpg");
        dto.setPageCount(250);
        dto.setPublisher("Spring Boot Publisher");
        dto.setPublishedYear(2024);
        dto.setGenre("Fiction");
        dto.setLanguage("de");

        String response = mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("Test Book")))
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        createdBookId = jsonNode.get("id").asLong();
    }

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void testGetBookById() throws Exception {
        mockMvc.perform(get("/api/books/{id}", createdBookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(createdBookId.intValue())))
                .andExpect(jsonPath("$.title", is("Test Book")));
    }

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void testSearchBooks() throws Exception {
        mockMvc.perform(get("/api/books/search")
                        .param("title", "Test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].title", containsString("Test")));
    }

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void testGetPopularBooks() throws Exception {
        mockMvc.perform(get("/api/books/popular"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void testGetBookByInvalidId_ReturnsNotFound() throws Exception {
        mockMvc.perform(get("/api/books/{id}", 999999))
                .andExpect(status().isNotFound());
    }
}
