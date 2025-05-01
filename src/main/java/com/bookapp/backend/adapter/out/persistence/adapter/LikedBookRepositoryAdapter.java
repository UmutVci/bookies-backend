package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.LikedBookEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.ILikedBookMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaLikedBookRepository;
import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.ports.out.ILikedBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LikedBookRepositoryAdapter implements ILikedBookRepository {

    @Autowired
    private IJpaLikedBookRepository iJpaLikedBookRepository;

    @Autowired
    private ILikedBookMapper iLikedBookMapper;

    @Override
    public List<LikedBook> findAll() {
        return iJpaLikedBookRepository
                .findAll()
                .stream()
                .map(iLikedBookMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<LikedBook> findById(LikedBookId id) {
        return iJpaLikedBookRepository.findById(id).map(iLikedBookMapper::entityToModel);
    }

    @Override
    public LikedBook save(LikedBook entity) {
        LikedBookEntity likedBookEntity = iLikedBookMapper.modelToEntity(entity);
        LikedBookEntity savedEntity = iJpaLikedBookRepository.save(likedBookEntity);
        return iLikedBookMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(LikedBookId id) {
        iJpaLikedBookRepository.deleteById(id);
    }

    @Override
    public LikedBook update(LikedBook dto, LikedBookId id) {
        // TODO: Update logic will be implemented later
        return null;
    }
}
