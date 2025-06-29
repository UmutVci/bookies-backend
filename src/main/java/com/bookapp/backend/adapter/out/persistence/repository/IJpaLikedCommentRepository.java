package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.LikedCommentEntity;
import com.bookapp.backend.domain.model.id.LikedCommentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaLikedCommentRepository extends JpaRepository<LikedCommentEntity, LikedCommentId> {
    Long countByComment_Id(Long commentId);
}