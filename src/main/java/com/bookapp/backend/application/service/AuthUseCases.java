package com.bookapp.backend.application.service;

import com.bookapp.backend.adapter.in.web.dto.request.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.out.persistence.adapter.UserRepositoryAdapter;
import com.bookapp.backend.adapter.out.persistence.mapper.IUserMapper;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.in.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUseCases implements IAuthService {

    private final UserRepositoryAdapter userRepositoryAdapter;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(User user) {

        userRepositoryAdapter.findByUsername(user.getUsername()).ifPresent(existing -> {
            throw new DataIntegrityViolationException("Username already taken");
        });

        userRepositoryAdapter.findByEmail(user.getEmail()).ifPresent(existing -> {
            throw new DataIntegrityViolationException("Email is already in use.");
        });

        return userRepositoryAdapter.save(user);
    }

    @Override
    public User login(User user) {
        User existingUser = userRepositoryAdapter.findByUsername(user.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User with username " + user.getUsername() + " was not found"));

        if (!passwordEncoder.matches(String.valueOf(user.getPassword()), existingUser.getPassword().toString())) {
            throw new BadCredentialsException("Invalid password");
        }

        return existingUser;
    }
}
