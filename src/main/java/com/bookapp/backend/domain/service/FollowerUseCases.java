package com.bookapp.backend.domain.service;

import com.bookapp.backend.adapter.out.persistence.entity.FollowerId;
import com.bookapp.backend.domain.model.Follower;
import com.bookapp.backend.domain.ports.in.IFollowerService;
import com.bookapp.backend.domain.ports.out.IFollowerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FollowerUseCases implements IFollowerService {

    private final IFollowerRepository followerRepository;

    @Override
    public List<Follower> getAll() {
        return followerRepository.findAll();
    }

    @Override
    public Optional<Follower> getById(FollowerId followerId) {
        return Optional.empty();
    }

    @Override
    public Follower create(Follower follower) {
        return followerRepository.save(follower);
    }

    @Override
    public void delete(FollowerId followerId) {

    }

    @Override
    public Follower update(FollowerId followerId, Follower object) {
        return null;
    }
}
