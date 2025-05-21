package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

@Data
public class UserResponseDTO extends RepresentationModel<UserResponseDTO> {
    private Long id;
    private String username;
    private String email;
    private LocalDate birthdayDate;
}
