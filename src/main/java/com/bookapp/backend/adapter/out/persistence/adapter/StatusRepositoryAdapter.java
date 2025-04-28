package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.ports.out.IStatusRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StatusRepositoryAdapter implements IStatusRepository {
    @Override
    public List<Status> findAll() {
        return List.of();
    }

    @Override
    public Optional<Status> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public Status save(Status entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public Status update(Status dto, Long aLong) {
        return null;
    }
}
