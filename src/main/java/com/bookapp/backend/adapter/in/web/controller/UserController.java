package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.UserUpdateRequestDTO;
import com.bookapp.backend.adapter.out.persistence.adapter.UserRepositoryAdapter;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.IUserService;
import com.bookapp.backend.adapter.in.web.dto.response.UserResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.UserWebMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(value = "/api/users", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;
    private final UserWebMapper userWebMapper;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        User user = userService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + id + " not found"));

        UserResponseDTO response = userWebMapper.toResponseDTO(user);
        response.add(linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel());
        response.add(linkTo(methodOn(UserController.class).updateUserById(id, null)).withRel("update"));
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));

        return ResponseEntity
                .ok()
                .body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("#id == authentication.principal.id")
    public ResponseEntity<UserResponseDTO> updateUserById(@PathVariable Long id, @Valid @RequestBody UserUpdateRequestDTO updateRequestDTO) {
        User updatedUser = userWebMapper.updateRequestDTOtoDomain(updateRequestDTO);
        User updated = userService.update(id, updatedUser);
        UserResponseDTO response = userWebMapper.toResponseDTO(updated);

        if (!authenticatedUserId.equals(id)) {
            throw new AccessDeniedException("You are not allowed to modify this user.");
        }

        response.add(linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel());
        response.add(linkTo(methodOn(AuthController.class).logout()).withRel("logout"));

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long id) {
        userService.getById(id).ifPresentOrElse(value -> {
                    userService.delete(id);
                },
                () -> {
                    throw new EntityNotFoundException("User with id " + id + " not found");
                }
        );
        return ResponseEntity
                .noContent()
                .build();
    }
}

