package com.bookapp.backend.adapter.in.web.dto.request.book;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookRequestDTO {
    private Long id;
    private Long authorId;
    @NotBlank(message = "Buchtitel darf nicht leer sein")
    private String title;
    @NotBlank(message = "ISBN darf nicht leer sein")
    private String isbn;
}
