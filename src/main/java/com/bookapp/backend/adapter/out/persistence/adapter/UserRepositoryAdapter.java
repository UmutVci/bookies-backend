package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IUserMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaUserRepository;
import com.bookapp.backend.domain.model.user.User;
import com.bookapp.backend.domain.ports.out.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements IUserRepository {

    @Autowired
    private IJpaUserRepository iJpaUserRepository;

    @Autowired
    private IUserMapper iUserMapper;

    @Override
    public List<User> findAll() {
        return iJpaUserRepository
                .findAll()
                .stream()
                .map(iUserMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return iJpaUserRepository.findById(aLong).map(iUserMapper::entityToModel);
    }

    @Override
    public User save(User entity) {
        UserEntity userEntity = iUserMapper.modelToEntity(entity);
        UserEntity savedEntity = iJpaUserRepository.save(userEntity);
        return iUserMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaUserRepository.deleteById(aLong);
    }

    @Override
    public User update(User dto, Long aLong) {
        // TODO: Update logic will be implemented later
        return null;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return iJpaUserRepository.findByUsername(username).map(iUserMapper::entityToModel);
    }
    public Optional<UserEntity> findByEmail(String email){
        return iJpaUserRepository.findByEmail(email);
    }
}
