package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserLoginResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserRegisterResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.IUserWebMapper;
import com.bookapp.backend.application.service.AuthUseCases;
import com.bookapp.backend.application.service.JwtUseCases;
import com.bookapp.backend.domain.model.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Controller("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtUseCases jwtService;
    private final IUserWebMapper iUserWebMapper;
    private final AuthUseCases authService;

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDTO> login(@RequestBody UserLoginRequestDTO dto) {
        User user = iUserWebMapper.toDomain(dto);
        User authenticatedUser = authService.login(user);

        String jwt = jwtService.generateToken(authenticatedUser);

        UserLoginResponseDTO response = new UserLoginResponseDTO();
        response.setId(authenticatedUser.getId());
        response.setUsername(authenticatedUser.getUsername());
        response.setToken(jwt);
        response.add(linkTo(methodOn(AuthController.class).login(null)).withSelfRel());

        return ResponseEntity.ok(response);
    }
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDTO> register(@RequestBody UserLoginRequestDTO dto) {
        // 1. DTO → Domain
        User user = iUserWebMapper.toDomain(dto);

        // 2. Service: kullanıcıyı kaydet
        User savedUser = authService.register(user);

        // 3. Domain → DTO
        UserRegisterResponseDTO responseDto = UserRegisterResponseDTO.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .message("Registration successful")
                .build();

        // 4. HATEOAS linkleri ekle
        responseDto.add(linkTo(methodOn(AuthController.class).register(null)).withSelfRel());
        responseDto.add(linkTo(methodOn(AuthController.class).login(null)).withRel("login"));

        return ResponseEntity.ok(responseDto);
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok("Logged out successfully. // For security reasons, the token should be deleted from client storage after logout.");
    }
}
