package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.model.follower.Follower;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IFollowerRepository extends IBaseRepository<Follower, FollowerId> {

}
