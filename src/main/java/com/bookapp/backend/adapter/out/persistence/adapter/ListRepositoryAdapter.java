package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.ListEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IListMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaListRepository;
import com.bookapp.backend.domain.model.list.List;
import com.bookapp.backend.domain.ports.out.IListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ListRepositoryAdapter implements IListRepository {

    @Autowired
    private IJpaListRepository iJpaListRepository;

    @Autowired
    private IListMapper iListMapper;

    @Override
    public java.util.List<List> findAll() {
        return iJpaListRepository
                .findAll()
                .stream()
                .map(iListMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<List> findById(Long aLong) {
        return iJpaListRepository.findById(aLong).map(iListMapper::entityToModel);
    }

    @Override
    public List save(List entity) {
        ListEntity listEntity = iListMapper.modelToEntity(entity);
        ListEntity savedEntity = iJpaListRepository.save(listEntity);
        return iListMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaListRepository.deleteById(aLong);
    }

    @Override
    public List update(List dto, Long aLong) {
        // TODO: Update logic will be implemented later
        return null;
    }
}