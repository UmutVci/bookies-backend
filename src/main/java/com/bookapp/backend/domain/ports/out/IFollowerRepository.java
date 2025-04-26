package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.FollowerId;
import com.bookapp.backend.domain.model.Follower;

public interface IFollowerRepository extends IBaseRepository<Follower, FollowerId> {
}
