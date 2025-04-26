package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.adapter.out.persistence.entity.LikedBookId;
import com.bookapp.backend.domain.model.LikedBook;

public interface ILikedBookService extends IBaseService<LikedBook, LikedBookId> {
}
