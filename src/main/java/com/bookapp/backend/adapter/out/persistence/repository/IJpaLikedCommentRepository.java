package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.LikedCommentEntity;
import com.bookapp.backend.domain.model.id.LikedCommentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaLikedCommentRepository extends JpaRepository<LikedCommentEntity, LikedCommentId> {
    @Query("select count(u) from LikedCommentEntity u where u.comment.id = :commentId")
    Long countByComment_Id(@Param("commentId") Long commentId);

    @Query("select count(u) from LikedCommentEntity u where u.comment.book.id = :bookId")
    Long countLikedCommentsByBookId(@Param("bookId") Long bookId);
}