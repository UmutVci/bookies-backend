package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaBookRepository extends IJpaBaseRepository<BookEntity, Long>{
}
