package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.book.Comment;
import com.bookapp.backend.domain.ports.out.ICommentRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CommentRepositoryAdapter implements ICommentRepository {
    @Override
    public List<Comment> findAll() {
        return List.of();
    }

    @Override
    public Optional<Comment> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public Comment save(Comment entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public Comment update(Comment dto, Long aLong) {
        return null;
    }
}
