package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserRegisterResponseDTO;
import com.bookapp.backend.domain.model.base.NonNegativeInteger;
import com.bookapp.backend.domain.model.user.User;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Component
public class IUserWebMapper {

    public User toDomain(UserLoginRequestDTO dto) {
        return new User(
                dto.getUsername(),
                null,
                dto.getPassword(),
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

    //  TODO : String encodedPassword = passwordEncoder.encode(rawPassword);
    //  TODO : Sifre model User a cevrilirken kesinlikle burada sifrelenmeli!!!
}
