package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorBookId;
import com.bookapp.backend.domain.model.AuthorBook;

public interface IAuthorBookRepository extends IBaseRepository<AuthorBook, AuthorBookId> {
}
