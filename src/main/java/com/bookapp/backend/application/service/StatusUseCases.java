package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.status.Status;
import com.bookapp.backend.domain.ports.in.IStatusService;
import com.bookapp.backend.domain.ports.out.IStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StatusUseCases implements IStatusService {

    private final IStatusRepository statusRepository;

    @Override
    public List<Status> getAll() {
        return statusRepository.findAll();
    }

    @Override
    public Optional<Status> getById(Long id) {
        return statusRepository.findById(id);
    }

    @Override
    public Status create(Status status) {
        return statusRepository.save(status);
    }

    @Override
    public void delete(Long id) {
        statusRepository.deleteById(id);
    }

    @Override
    public Status update(Long id, Status status) {
        return statusRepository.update(status, id);
    }
}
