package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CommentRequestDTO {
    @NotBlank (message = "CommentID muss zugewiesen worden sein")
    private long commentId;
    @NotBlank (message = "UserID muss zugewiesen worden sein")
    private long userId;
    @NotBlank (message = "BookID muss zugewiesen worden sein")
    private long bookId;
    @NotBlank (message = "Eine Wert soll eingegeben worden sein")
    private int score;
    @NotBlank (message = "Kommentar muss eingegeben worden sein")
    private String comment;
}
