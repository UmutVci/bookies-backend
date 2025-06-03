package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.user.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.user.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.user.UserLoginResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.user.UserRegisterResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.UserWebLoginMapper;
import com.bookapp.backend.adapter.in.web.mapper.UserWebRegisterMapper;
import com.bookapp.backend.application.service.AuthUseCases;
import com.bookapp.backend.application.service.JwtUseCases;
import com.bookapp.backend.domain.model.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtUseCases jwtService;
    private final UserWebLoginMapper userWebLoginMapper;
    private final UserWebRegisterMapper userWebRegisterMapper;
    private final AuthUseCases authService;

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDTO> login(@Valid @RequestBody UserLoginRequestDTO dto) {
        User user = userWebLoginMapper.toDomain(dto);
        User authenticatedUser = authService.login(user);

        String jwt = jwtService.generateToken(authenticatedUser);

        UserLoginResponseDTO response = new UserLoginResponseDTO();
        response.setId(authenticatedUser.getId());
        response.setUsername(authenticatedUser.getUsername());
        response.setToken(jwt);

        response.add(linkTo(methodOn(AuthController.class).login(null)).withSelfRel());
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));
        response.add(linkTo(methodOn(UserController.class).getUserById(authenticatedUser.getId())).withRel("profile"));

        return ResponseEntity
                .ok()
                .body(response);
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDTO> register(@Valid @RequestBody UserRegisterRequestDTO dto) {
        User user = userWebRegisterMapper.toDomain(dto);

        User savedUser = authService.register(user);

        UserRegisterResponseDTO responseDto = userWebRegisterMapper.toRegisterResponseDto(savedUser);

        responseDto.add(linkTo(methodOn(AuthController.class).register(null)).withSelfRel());
        responseDto.add(linkTo(methodOn(AuthController.class).login(null)).withRel("login"));

        return ResponseEntity
                .created(linkTo(methodOn(UserController.class).getUserById(savedUser.getId())).toUri())
                .body(responseDto);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity
                .noContent()
                .build();
    }
}
