package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;

@Data
public class AuthorBookResponseDTO extends BaseResponseDTO<AuthorBookResponseDTO> {
    private Long authorId;
    private Long bookId;
}
