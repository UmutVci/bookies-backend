package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;


public class BookRequestDTO {
    @NotBlank(message = "Buchtitel darf nicht leer sein")
    private String title;
    @NotBlank(message = "ISBN darf nicht leer sein")
    private String isbn;
}
