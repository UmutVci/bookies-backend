package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.id.LikedCommentId;
import com.bookapp.backend.domain.model.likedcomment.LikedComment;

public interface ILikedCommentRepository extends IBaseRepository<LikedComment, LikedCommentId> {
    boolean existsByUserIdAndCommentId(Long userId, Long commentId);

    Long countByCommentId(Long commentId);

    Long countLikedCommentsByBookId(Long bookId);

}
