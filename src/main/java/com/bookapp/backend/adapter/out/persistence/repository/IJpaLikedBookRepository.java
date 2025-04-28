package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.LikedBookEntity;
import com.bookapp.backend.domain.model.id.LikedBookId;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaLikedBookRepository extends IJpaBaseRepository<LikedBookEntity, LikedBookId>{
}
