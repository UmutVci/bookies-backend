package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BooksStatusRequestDTO {
    @NotBlank (message = "UserID muss zugewiesen worden sein")
    private long userId;
    @NotBlank (message = "BookID muss zugewiesen worden sein")
    private long bookId;
    @NotBlank (message = "StatusID muss zugewiesen worden sein")
    private int statusId;
}
