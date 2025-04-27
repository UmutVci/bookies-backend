package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public class BooksInListRequestDTO {
    @NotBlank (message = "ListID muss zugewiesen worden sein")
    private long listId;
    @NotBlank (message = "BookID muss zugewiesen worden sein")
    private long bookId;
}
