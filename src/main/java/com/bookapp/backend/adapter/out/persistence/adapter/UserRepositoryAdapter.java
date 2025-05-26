package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.UserPersistenceMapper;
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
    private UserPersistenceMapper userPersistenceMapper;

    @Override
    public List<User> findAll() {
        return iJpaUserRepository
                .findAll()
                .stream()
                .map(userPersistenceMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return iJpaUserRepository.findById(aLong).map(userPersistenceMapper::entityToModel);
    }

    @Override
    public User save(User entity) {
        UserEntity userEntity = userPersistenceMapper.modelToEntity(entity);
        UserEntity savedEntity = iJpaUserRepository.save(userEntity);
        return userPersistenceMapper.entityToModel(savedEntity);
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
        return iJpaUserRepository.findByUsername(username).map(userPersistenceMapper::entityToModel);
    }
    public Optional<UserEntity> findByEmail(String email){
        return iJpaUserRepository.findByEmail(email);
    }
}
