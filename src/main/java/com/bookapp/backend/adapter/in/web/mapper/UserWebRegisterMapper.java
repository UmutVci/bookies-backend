package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserRegisterResponseDTO;
import com.bookapp.backend.domain.model.base.NonNegativeInteger;
import com.bookapp.backend.domain.model.user.Email;
import com.bookapp.backend.domain.model.user.User;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserWebRegisterMapper {

    public User toDomain(UserRegisterRequestDTO dto) {
        return new User(
                dto.getUsername(),
                dto.getEmail(),
                passwordEncoder.encode(dto.getPassword()),
                null
        );
    }

    public UserRegisterResponseDTO toRegisterResponseDto(User user) {
        UserRegisterResponseDTO dto = new UserRegisterResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setMessage("Registration successful");

        return dto;
    }

    private final PasswordEncoder passwordEncoder;


}
