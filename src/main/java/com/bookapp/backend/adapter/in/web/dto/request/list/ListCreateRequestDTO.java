package com.bookapp.backend.adapter.in.web.dto.request.list;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ListRequestDTO {

    @NotNull(message = "Listenname darf nicht null sein")
    private String name;

    @NotNull(message = "User ID darf nicht null sein")
    private Long userId;
}
