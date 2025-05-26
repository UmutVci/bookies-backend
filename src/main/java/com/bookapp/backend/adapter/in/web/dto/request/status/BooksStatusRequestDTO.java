package com.bookapp.backend.adapter.in.web.dto.request.status;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BooksStatusRequestDTO {

    @NotNull(message = "BookID muss zugewiesen worden sein")
    private Long bookId;

    @NotNull(message = "StatusID muss zugewiesen worden sein")
    private Long statusId;
}
