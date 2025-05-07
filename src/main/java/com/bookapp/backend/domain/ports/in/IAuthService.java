package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.adapter.in.web.dto.request.UserLoginRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.UserRegisterRequestDTO;
import com.bookapp.backend.domain.model.user.User;

public interface IAuthService {
    public User register(User user);
    public User login(User user);
}
