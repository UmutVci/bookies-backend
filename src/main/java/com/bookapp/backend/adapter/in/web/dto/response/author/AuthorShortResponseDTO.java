package com.bookapp.backend.adapter.in.web.dto.response.author;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class AuthorShortResponseDTO {
    private Long id;
    private String name;
}
