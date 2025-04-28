package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.FollowerEntity;
import com.bookapp.backend.domain.model.id.FollowerId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaFollowerRepository extends JpaRepository<FollowerEntity, FollowerId> {
}