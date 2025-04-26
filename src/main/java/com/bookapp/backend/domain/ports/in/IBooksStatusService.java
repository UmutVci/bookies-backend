package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.adapter.out.persistence.entity.BooksStatusId;
import com.bookapp.backend.domain.model.BooksStatus;

public interface IBooksStatusService extends IBaseService<BooksStatus, BooksStatusId> {
}
