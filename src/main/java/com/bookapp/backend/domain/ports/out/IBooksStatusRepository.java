package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.BooksStatusId;
import com.bookapp.backend.domain.model.BooksStatus;

public interface IBooksStatusRepository extends IBaseRepository<BooksStatus, BooksStatusId> {
}
