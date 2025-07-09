package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.model.follower.LikedBook;

public interface ILikedBookRepository extends IBaseRepository<LikedBook, LikedBookId>{
    int countByBookId(Long bookId);
}
