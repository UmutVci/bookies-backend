package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.user.User;

import java.util.Optional;

public interface IUserRepository extends IBaseRepository<User, Long>{
    Optional<User> findByUsername(String username);
}
