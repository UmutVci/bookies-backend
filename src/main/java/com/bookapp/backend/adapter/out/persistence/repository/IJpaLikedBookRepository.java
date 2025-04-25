package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.LikedBookEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaLikedBookRepository extends IJpaBaseRepository<LikedBookEntity, Long>{
}
