package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.CommentEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.CommentPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaCommentRepository;
import com.bookapp.backend.domain.model.book.Comment;
import com.bookapp.backend.domain.ports.out.ICommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CommentRepositoryAdapter implements ICommentRepository {

    @Autowired
    private IJpaCommentRepository iJpaCommentRepository;
    @Autowired
    private CommentPersistenceMapper iCommentMapper;

    @Override
    public List<Comment> findAll() {
        return iJpaCommentRepository
                .findAll()
                .stream()
                .map(iCommentMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<Comment> findById(Long aLong) {
        return iJpaCommentRepository.findById(aLong).map(iCommentMapper::entityToModel);
    }

    @Override
    public Comment save(Comment entity) {
        CommentEntity commentEntity = iCommentMapper.modelToEntity(entity);
        CommentEntity savedEntity = iJpaCommentRepository.save(commentEntity);
        return iCommentMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaCommentRepository.deleteById(aLong);
    }

    @Override
    public Comment update(Comment dto, Long aLong) {
        // TODO: Update logic will be implemented later
        return null;
    }
}