package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;

@Data
public class BookResponseDTO extends BaseResponseDTO<BookResponseDTO> {
    private String title;
    private String isbn;
    private Long authorId;
    private String authorName;
}
