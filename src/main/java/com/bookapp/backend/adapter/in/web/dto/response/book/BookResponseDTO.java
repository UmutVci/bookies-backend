package com.bookapp.backend.adapter.in.web.dto.response.book;

import com.bookapp.backend.adapter.in.web.dto.response.common.AuthorShortResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class BookResponseDTO extends RepresentationModel<BookResponseDTO> {
    private final Long id;
    private final String title;
    private final String isbn;
    private final String description;
    private final String coverImageUrl;
    private final Integer pageCount;
    private final String publisher;
    private final Integer publishedYear;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final AuthorShortResponseDTO author;
}
