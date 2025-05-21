package com.bookapp.backend.adapter.in.web.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.UserUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserRegisterResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserResponseDTO;
import com.bookapp.backend.domain.model.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserWebMapper {
    private final PasswordEncoder passwordEncoder;

    public User toDomain(UserLoginRequestDTO dto) {
        return new User(
                dto.getUsername(),
                null,
                dto.getPassword(),
                null
        );
    }

    public User updateRequestDTOtoDomain(UserUpdateRequestDTO dto){
        return new User(
                dto.getUsername(),
                dto.getEmail(),
                passwordEncoder.encode(dto.getPassword()),
                dto.getBirthdayDate()
        );
    }

    public UserResponseDTO toResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setBirthdayDate(user.getBirthdayDate());
        return dto;
    }


    //  TODO : String encodedPassword = passwordEncoder.encode(rawPassword);
    //  TODO : Sifre model User a cevrilirken kesinlikle burada sifrelenmeli!!!
}
