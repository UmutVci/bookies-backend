package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.model.follower.LikedBook;

public interface ILikedBookService extends IBaseService<LikedBook, LikedBookId> {
    int countByBookId(Long bookId);
}
