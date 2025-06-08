package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.CommentEntity;
import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bookapp.backend.domain.model.book.Comment;
import java.util.List;
import java.util.Optional;

@Repository
public interface IJpaCommentRepository extends JpaRepository<CommentEntity, Long> {
    Page<CommentEntity> findAllByBookId(Long bookId, Pageable pageable);
}