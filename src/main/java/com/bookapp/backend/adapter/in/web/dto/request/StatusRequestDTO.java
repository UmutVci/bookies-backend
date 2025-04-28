package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusRequestDTO {

    @NotNull(message = "Statusname darf nicht null sein")
    private String statusName;

    @NotNull(message = "User ID darf nicht null sein")
    private Long userId;
}
