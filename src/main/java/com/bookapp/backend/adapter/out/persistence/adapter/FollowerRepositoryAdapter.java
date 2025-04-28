package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.ports.out.IFollowerRepository;
import com.bookapp.backend.domain.model.id.FollowerId;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FollowerRepositoryAdapter implements IFollowerRepository {

    @Override
    public List<Follower> findAll() {
        return List.of();
    }

    @Override
    public Optional<Follower> findById(FollowerId id) {
        return Optional.empty();
    }

    @Override
    public Follower save(Follower follower) {
        return null;
    }

    @Override
    public void deleteById(FollowerId id) {
    }

    @Override
    public Follower update(Follower follower, FollowerId id) {
        return null;
    }
}
