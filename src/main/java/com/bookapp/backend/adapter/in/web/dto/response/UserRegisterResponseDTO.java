package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Builder;
import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

@Data
@Builder
public class UserRegisterResponseDTO extends RepresentationModel<UserRegisterResponseDTO> {
    private Long id;
    private String username;
    private String message;
}
