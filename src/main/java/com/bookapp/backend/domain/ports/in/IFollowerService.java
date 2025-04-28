package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.model.follower.Follower;

public interface IFollowerService extends IBaseService<Follower, FollowerId> {}
