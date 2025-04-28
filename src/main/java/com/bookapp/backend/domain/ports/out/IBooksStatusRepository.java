package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.id.BooksStatusId;
import com.bookapp.backend.domain.model.status.BooksStatus;

public interface IBooksStatusRepository extends IBaseRepository<BooksStatus, BooksStatusId> {
}
