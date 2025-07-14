package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.status.BooksStatusRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.status.StatusResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.BooksStatusWebMapper;
import com.bookapp.backend.domain.model.id.BooksStatusId;
import com.bookapp.backend.domain.ports.in.IBooksStatusService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Books Status", description = "Endpoints for managing book statuses")
@RestController
@RequestMapping(value = "/api/books-status", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class BooksStatusController {

    private final IBooksStatusService booksService;
    private final BooksStatusWebMapper booksStatusWebMapper;

    @Operation(summary = "Add a status to a book for a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book status added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    @PostMapping
    public ResponseEntity<Void> addBookStatus(@Valid @RequestBody BooksStatusRequestDTO requestDTO) {
        var entity = booksStatusWebMapper.toDomain(requestDTO);
        booksService.create(entity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Operation(summary = "Remove a status from a book for a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Book status removed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> removeBookStatus(@Valid @RequestBody BooksStatusRequestDTO requestDTO) {
        booksService.delete(new BooksStatusId(requestDTO.getUserId(), requestDTO.getBookId()));
        return ResponseEntity.noContent().build();
    }
}
