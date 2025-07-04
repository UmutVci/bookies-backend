package com.bookapp.ControllerTests;

import com.bookapp.backend.adapter.in.web.controller.AuthorController;
import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.author.AuthorUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.author.AuthorResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.AuthorWebMapper;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.in.IAuthorService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthorControllerTest {

    @InjectMocks
    private AuthorController authorController;

    @Mock
    private IAuthorService authorService;

    @Mock
    private AuthorWebMapper authorWebMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllAuthors_ReturnsList() {
        // Arrange
        List<Author> authors = List.of(new Author(), new Author());
        when(authorService.getAll()).thenReturn(authors);

        AuthorResponseDTO dto1 = new AuthorResponseDTO();
        AuthorResponseDTO dto2 = new AuthorResponseDTO();

        when(authorWebMapper.toResponseDto(any(Author.class)))
                .thenReturn(dto1)
                .thenReturn(dto2);

        // Act
        ResponseEntity<List<AuthorResponseDTO>> response = authorController.getAllAuthors();

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).hasSize(2);
        verify(authorService, times(1)).getAll();
        verify(authorWebMapper, times(2)).toResponseDto(any(Author.class));
    }

    @Test
    void getAuthorById_Found_ReturnsDto() {
        // Arrange
        Long id = 1L;
        Author author = new Author();
        author.setId(id);
        when(authorService.getById(id)).thenReturn(Optional.of(author));

        AuthorResponseDTO dto = new AuthorResponseDTO();
        dto.setId(id);
        when(authorWebMapper.toResponseDto(author)).thenReturn(dto);

        // Act
        ResponseEntity<AuthorResponseDTO> response = authorController.getAuthorById(id);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(dto);
        verify(authorService).getById(id);
        verify(authorWebMapper).toResponseDto(author);
    }

    @Test
    void getAuthorById_NotFound_ThrowsException() {
        // Arrange
        Long id = 99L;
        when(authorService.getById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> authorController.getAuthorById(id))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Author with id " + id + " not found");

        verify(authorService).getById(id);
    }

    @Test
    void createAuthor_ReturnsCreatedDto() {
        // Arrange
        AuthorCreateRequestDTO request = new AuthorCreateRequestDTO();
        request.setName("Test Author");

        Author authorDomain = new Author();
        authorDomain.setName("Test Author");

        Author createdAuthor = new Author();
        createdAuthor.setId(1L);
        createdAuthor.setName("Test Author");

        AuthorResponseDTO responseDto = new AuthorResponseDTO();
        responseDto.setId(1L);
        responseDto.setName("Test Author");

        when(authorWebMapper.toDomain(request)).thenReturn(authorDomain);
        when(authorService.create(authorDomain)).thenReturn(createdAuthor);
        when(authorWebMapper.toResponseDto(createdAuthor)).thenReturn(responseDto);

        // Act
        ResponseEntity<AuthorResponseDTO> response = authorController.createAuthor(request);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(201);
        assertThat(response.getBody()).isEqualTo(responseDto);
        verify(authorWebMapper).toDomain(request);
        verify(authorService).create(authorDomain);
        verify(authorWebMapper).toResponseDto(createdAuthor);
    }

    @Test
    void updateAuthor_ReturnsUpdatedDto() {
        // Arrange
        Long id = 1L;
        AuthorUpdateRequestDTO requestDTO = new AuthorUpdateRequestDTO();
        requestDTO.setId(id);
        requestDTO.setName("Updated Name");

        Author domainToUpdate = new Author();
        domainToUpdate.setId(id);
        domainToUpdate.setName("Updated Name");

        Author updatedAuthor = new Author();
        updatedAuthor.setId(id);
        updatedAuthor.setName("Updated Name");

        AuthorResponseDTO responseDTO = new AuthorResponseDTO();
        responseDTO.setId(id);
        responseDTO.setName("Updated Name");

        when(authorWebMapper.toDomain(requestDTO)).thenReturn(domainToUpdate);
        when(authorService.update(id, domainToUpdate)).thenReturn(updatedAuthor);
        when(authorWebMapper.toResponseDto(updatedAuthor)).thenReturn(responseDTO);

        // Act
        ResponseEntity<AuthorResponseDTO> response = authorController.updateAuthor(id, requestDTO);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(responseDTO);
        verify(authorWebMapper).toDomain(requestDTO);
        verify(authorService).update(id, domainToUpdate);
        verify(authorWebMapper).toResponseDto(updatedAuthor);
    }

    @Test
    void deleteAuthor_ExistingId_Deletes() {
        // Arrange
        Long id = 1L;
        Author existingAuthor = new Author();
        existingAuthor.setId(id);

        when(authorService.getById(id)).thenReturn(Optional.of(existingAuthor));

        // Act
        ResponseEntity<?> response = authorController.deleteAuthor(id);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        verify(authorService).getById(id);
        verify(authorService).delete(id);
    }

    @Test
    void deleteAuthor_NotFound_ThrowsException() {
        // Arrange
        Long id = 99L;
        when(authorService.getById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> authorController.deleteAuthor(id))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Author with id " + id + " not found");

        verify(authorService).getById(id);
        verify(authorService, never()).delete(anyLong());
    }

    @Test
    void searchAuthor_ReturnsCollectionModel() {
        // Arrange
        String keyword = "test";
        int page = 0;
        int size = 2;

        Author author1 = new Author();
        author1.setId(1L);
        Author author2 = new Author();
        author2.setId(2L);

        List<Author> authors = List.of(author1, author2);
        Page<Author> authorPage = new PageImpl<>(authors);

        when(authorService.searchAuthor(keyword, page, size)).thenReturn(authorPage);

        AuthorResponseDTO dto1 = new AuthorResponseDTO();
        dto1.setId(1L);
        AuthorResponseDTO dto2 = new AuthorResponseDTO();
        dto2.setId(2L);

        when(authorWebMapper.toResponseDto(author1)).thenReturn(dto1);
        when(authorWebMapper.toResponseDto(author2)).thenReturn(dto2);

        // Act
        ResponseEntity<?> response = authorController.searchAuthor(keyword, page, size);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
    }
}
