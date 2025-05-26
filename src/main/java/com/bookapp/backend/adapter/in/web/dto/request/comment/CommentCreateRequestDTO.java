package com.bookapp.backend.adapter.in.web.dto.request.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDTO {
    @NotNull(message = "CommentID muss zugewiesen worden sein")
    private Long id;
    @NotNull (message = "UserID muss zugewiesen worden sein")
    private Long userId;
    @NotNull(message = "BookID muss zugewiesen worden sein")
    private Long bookId;
    @NotNull(message = "Eine Wert soll eingegeben worden sein")
    private Integer score;
    @NotBlank (message = "Kommentar muss eingegeben worden sein")
    private String comment;
}
