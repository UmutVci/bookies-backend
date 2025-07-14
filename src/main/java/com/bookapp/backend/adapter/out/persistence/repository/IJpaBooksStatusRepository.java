package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.BooksStatusEntity;
import com.bookapp.backend.domain.model.id.BooksStatusId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaBooksStatusRepository extends JpaRepository<BooksStatusEntity, BooksStatusId> {
}
