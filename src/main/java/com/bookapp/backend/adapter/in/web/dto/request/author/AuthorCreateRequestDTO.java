package com.bookapp.backend.adapter.in.web.dto.request.author;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorRequestDTO {
    private long id;
    @NotBlank(message = "Autorname darf nicht leer sein")
    private String name;

    private String description;
}
