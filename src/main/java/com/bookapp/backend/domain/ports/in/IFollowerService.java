package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.adapter.out.persistence.entity.FollowerId;
import com.bookapp.backend.domain.model.Follower;

public interface IFollowerService extends IBaseService<Follower, FollowerId> {}
