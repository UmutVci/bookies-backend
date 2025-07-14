package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.id.BooksStatusId;
import com.bookapp.backend.domain.model.status.BooksStatus;
import org.springframework.stereotype.Service;

public interface IBooksStatusService extends IBaseService<BooksStatus, BooksStatusId> {
}
