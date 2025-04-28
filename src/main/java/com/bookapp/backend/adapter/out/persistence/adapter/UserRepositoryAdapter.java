package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements IUserRepository {
    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public User save(User entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public User update(User dto, Long aLong) {
        return null;
    }
}
