package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

@Data
public class UserLoginResponseDTO extends RepresentationModel<UserLoginResponseDTO> {
    private Long id;
    private String username;
    private String token;
}
