package com.bookapp.backend.adapter.in.web.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class AuthorBookRequestDTO {
    private Long id;
    @NotNull(message = "Author-ID darf nicht null sein")
    private Long authorId;

    @NotNull(message = "Book-ID darf nicht null sein")
    private Long bookId;
}
