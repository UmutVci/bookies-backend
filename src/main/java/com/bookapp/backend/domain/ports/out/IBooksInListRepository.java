package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.BooksInListId;
import com.bookapp.backend.domain.model.BooksInList;

public interface IBooksInListRepository extends IBaseRepository<BooksInList, BooksInListId> {
}
