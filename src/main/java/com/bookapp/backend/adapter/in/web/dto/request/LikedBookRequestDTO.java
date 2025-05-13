package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LikedBookRequestDTO {
    private Long id;
    @NotNull(message = "User ID darf nicht null sein")
    private Long userId;

    @NotNull(message = "Book ID darf nicht null sein")
    private Long bookId;
}
