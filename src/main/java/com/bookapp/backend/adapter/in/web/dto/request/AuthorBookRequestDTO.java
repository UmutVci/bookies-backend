package com.bookapp.backend.adapter.in.web.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorBookRequestDTO {

    @NotNull(message = "Author-ID darf nicht null sein")
    private Long authorId;

    @NotNull(message = "Book-ID darf nicht null sein")
    private Long bookId;
}
