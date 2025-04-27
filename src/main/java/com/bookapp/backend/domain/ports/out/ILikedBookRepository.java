package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.LikedBookId;
import com.bookapp.backend.domain.model.LikedBook;

public interface ILikedBookRepository extends IBaseRepository<LikedBook, LikedBookId>{
}
