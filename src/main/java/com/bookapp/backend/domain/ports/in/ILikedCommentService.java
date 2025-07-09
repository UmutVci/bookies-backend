package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.id.LikedCommentId;
import com.bookapp.backend.domain.model.likedcomment.LikedComment;

public interface ILikedCommentService extends IBaseService<LikedComment, LikedCommentId> {
    boolean isCommentLiked(Long userId, Long commentId);

    Long countByCommentId(Long commentId);

    Long countLikedCommentsByBookId(Long bookId);

}