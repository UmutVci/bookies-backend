package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.book.Comment;
import com.bookapp.backend.domain.ports.in.ICommentService;
import com.bookapp.backend.domain.ports.out.ICommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentUseCases implements ICommentService {

    private final ICommentRepository commentRepository;

    @Override
    public List<Comment> getAll() {
        return commentRepository.findAll();
    }

    @Override
    public Optional<Comment> getById(Long id) {
        return commentRepository.findById(id);
    }

    @Override
    public Comment create(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }

    @Override
    public Comment update(Long id, Comment comment) {
        return commentRepository.update(comment, id);
    }
}
