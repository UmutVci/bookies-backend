package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.model.follower.Follower;

public interface IFollowerRepository extends IBaseRepository<Follower, FollowerId> {
}
