package com.bookapp.backend.application.service;

import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.bookapp.backend.domain.ports.in.IListService;
import com.bookapp.backend.domain.ports.out.IListRepository;

@Service
@RequiredArgsConstructor
public class ListUseCases implements IListService {

    private final IListRepository listRepository;

    @Override
    public List<com.bookapp.backend.domain.model.list.List> getAll() {
        return listRepository.findAll();
    }

    @Override
    public Optional<com.bookapp.backend.domain.model.list.List> getById(Long id) {
        return listRepository.findById(id);
    }

    @Override
    public com.bookapp.backend.domain.model.list.List create(com.bookapp.backend.domain.model.list.List list) {
        return listRepository.save(list);
    }

    @Override
    public void delete(Long id) {
        listRepository.deleteById(id);
    }

    @Override
    public com.bookapp.backend.domain.model.list.List update(Long id, com.bookapp.backend.domain.model.list.List list) {
        return listRepository.update(list, id);
    }
}
