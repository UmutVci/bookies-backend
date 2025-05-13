package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BooksInListRequestDTO {
    private long id;
    @NotNull(message = "ListID muss zugewiesen worden sein")
    private long listId;
    @NotNull(message = "BookID muss zugewiesen worden sein")
    private long bookId;
}
