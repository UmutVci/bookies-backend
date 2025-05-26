package com.bookapp.backend.adapter.in.web.dto.response.author;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AuthorResponseDTO {
    private Long id;
    private String name;
    private String description;
    private int bookCount;
}
