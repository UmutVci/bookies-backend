package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.model.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IFollowerRepository extends IBaseRepository<Follower, FollowerId> {
    List<User> getAllFollowersByUserId(Long id);
    List<User> getAllFollowedUsersByUserId(Long id);
    Long getFollowerCountByUserId(Long userId);
    Long getFollowedCountByUserId(Long userId);

}
