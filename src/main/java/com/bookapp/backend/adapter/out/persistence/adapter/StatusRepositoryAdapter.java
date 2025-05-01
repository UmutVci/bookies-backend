package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.StatusEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IStatusMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaStatusRepository;
import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.ports.out.IStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StatusRepositoryAdapter implements IStatusRepository {

    @Autowired
    private IJpaStatusRepository iJpaStatusRepository;

    @Autowired
    private IStatusMapper iStatusMapper;

    @Override
    public List<Status> findAll() {
        return iJpaStatusRepository
                .findAll()
                .stream()
                .map(iStatusMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<Status> findById(Long aLong) {
        return iJpaStatusRepository.findById(aLong).map(iStatusMapper::entityToModel);
    }

    @Override
    public Status save(Status entity) {
        StatusEntity statusEntity = iStatusMapper.modelToEntity(entity);
        StatusEntity savedEntity = iJpaStatusRepository.save(statusEntity);
        return iStatusMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaStatusRepository.deleteById(aLong);
    }

    @Override
    public Status update(Status dto, Long aLong) {
        // TODO: Update logic will be implemented later
        return null;
    }
}
