package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorRequestDTO {

    @NotBlank(message = "Autorname darf nicht leer sein")
    private String name;

    private String description;
}
