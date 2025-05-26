package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class AuthorResponseDTO extends BaseResponseDTO<AuthorResponseDTO> {
    private String name;
    private String description;
}
