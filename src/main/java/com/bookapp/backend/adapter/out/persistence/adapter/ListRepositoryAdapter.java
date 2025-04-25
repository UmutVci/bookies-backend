package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.List;
import com.bookapp.backend.domain.ports.out.IListRepository;

import java.util.Optional;

public class ListRepositoryAdapter implements IListRepository {
    @Override
    public java.util.List<List> findAll() {
        return java.util.List.of();
    }

    @Override
    public Optional<List> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public List save(List entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public List update(List dto, Long aLong) {
        return null;
    }
}
