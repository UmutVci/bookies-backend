package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaAuthorRepository extends IJpaBaseRepository<AuthorEntity, Long> {
}
