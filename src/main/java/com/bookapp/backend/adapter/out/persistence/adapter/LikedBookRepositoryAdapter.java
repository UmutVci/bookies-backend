package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.LikedBook;
import com.bookapp.backend.domain.ports.out.ILikedBookRepository;

import java.util.List;
import java.util.Optional;

public class LikedBookRepositoryAdapter implements ILikedBookRepository {
    @Override
    public List<LikedBook> findAll() {
        return List.of();
    }

    @Override
    public Optional<LikedBook> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public LikedBook save(LikedBook entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public LikedBook update(LikedBook dto, Long aLong) {
        return null;
    }
}
