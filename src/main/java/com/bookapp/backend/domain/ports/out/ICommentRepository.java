package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.book.Comment;
import org.hibernate.query.Page;

import java.awt.print.Pageable;

public interface ICommentRepository extends IBaseRepository<Comment, Long> {
    Page<Comment> findAllByBookId(Long bookId, Pageable pageable);

}
