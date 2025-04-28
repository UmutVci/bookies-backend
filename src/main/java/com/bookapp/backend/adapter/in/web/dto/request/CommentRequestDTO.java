package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDTO {
    @NotNull(message = "CommentID muss zugewiesen worden sein")
    private long commentId;
    @NotNull (message = "UserID muss zugewiesen worden sein")
    private long userId;
    @NotNull(message = "BookID muss zugewiesen worden sein")
    private long bookId;
    @NotNull(message = "Eine Wert soll eingegeben worden sein")
    private int score;
    @NotBlank (message = "Kommentar muss eingegeben worden sein")
    private String comment;
}
