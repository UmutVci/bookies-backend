package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.CommentEntity;
import lombok.Lombok;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaCommentRepository extends IJpaBaseRepository<CommentEntity, Long>{
}
