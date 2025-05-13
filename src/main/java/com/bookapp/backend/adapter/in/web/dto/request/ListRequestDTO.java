package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ListRequestDTO {
    private Long id;
    @NotNull(message = "Listenname darf nicht null sein")
    private String name;

    @NotNull(message = "User ID darf nicht null sein")
    private Long userId;
}
