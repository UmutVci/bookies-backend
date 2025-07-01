package com.bookapp.backend.adapter.out.persistence.adapter;
import com.bookapp.backend.adapter.out.persistence.entity.FollowerEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.FollowerPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaFollowerRepository;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.ports.out.IFollowerRepository;
import com.bookapp.backend.domain.model.id.FollowerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class FollowerRepositoryAdapter implements IFollowerRepository {

    private final IJpaFollowerRepository jpaFollowerRepository;
    private final FollowerPersistenceMapper followerMapper;

    @Override
    public List<Follower> findAll() {
        return jpaFollowerRepository.findAll().stream()
                .map(followerMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Follower> findById(FollowerId id) {
        return jpaFollowerRepository.findById(id)
                .map(followerMapper::toDomain);
    }

    @Override
    public Follower save(Follower follower) {
        FollowerEntity entity = followerMapper.toEntity(follower);
        FollowerEntity saved = jpaFollowerRepository.save(entity);
        return followerMapper.toDomain(saved);
    }

    @Override
    public void deleteById(FollowerId id) {
        jpaFollowerRepository.deleteById(id);
    }

    @Override
    public Follower update(Follower follower, FollowerId id) {
        // TODO: Update logic will be implemented later
        FollowerEntity followerEntity = followerMapper.toEntity(follower);
        FollowerEntity updatedFollower = jpaFollowerRepository.save(followerEntity);
        return followerMapper.toDomain(updatedFollower);
    }
}
