package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.FollowerEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IFollowerMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaFollowerRepository;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.ports.out.IFollowerRepository;
import com.bookapp.backend.domain.model.id.FollowerId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FollowerRepositoryAdapter implements IFollowerRepository {

    @Autowired
    private IJpaFollowerRepository iJpaFollowerRepository;

    @Autowired
    private IFollowerMapper iFollowerMapper;

    @Override
    public List<Follower> findAll() {
        return iJpaFollowerRepository
                .findAll()
                .stream()
                .map(iFollowerMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<Follower> findById(FollowerId id) {
        return iJpaFollowerRepository.findById(id).map(iFollowerMapper::entityToModel);
    }

    @Override
    public Follower save(Follower follower) {
        FollowerEntity entity = iFollowerMapper.modelToEntity(follower);
        FollowerEntity saved = iJpaFollowerRepository.save(entity);
        return iFollowerMapper.entityToModel(saved);
    }

    @Override
    public void deleteById(FollowerId id) {
        iJpaFollowerRepository.deleteById(id);
    }

    @Override
    public Follower update(Follower follower, FollowerId id) {
        // TODO: Update logic will be implemented later
        return null;
    }
}

