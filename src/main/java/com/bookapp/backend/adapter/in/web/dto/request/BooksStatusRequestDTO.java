package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BooksStatusRequestDTO {
    @NotNull(message = "ID muss zugewiesen worden sein")
    private Long id;

    @NotNull(message = "UserID muss zugewiesen worden sein")
    private Long userId;

    @NotNull(message = "BookID muss zugewiesen worden sein")
    private Long bookId;

    @NotNull(message = "StatusID muss zugewiesen worden sein")
    private Long statusId;
}
