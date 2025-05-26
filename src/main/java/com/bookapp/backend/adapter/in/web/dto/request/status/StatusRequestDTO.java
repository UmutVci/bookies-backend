package com.bookapp.backend.adapter.in.web.dto.request.status;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusRequestDTO {
    private Long id;

    @NotNull(message = "Statusname darf nicht null sein")
    private String statusName;

}
