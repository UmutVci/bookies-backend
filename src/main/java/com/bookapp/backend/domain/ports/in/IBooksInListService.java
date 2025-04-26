package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.adapter.out.persistence.entity.BooksInListId;
import com.bookapp.backend.domain.model.BooksInList;

public interface IBooksInListService extends IBaseService<BooksInList, BooksInListId> {
}
