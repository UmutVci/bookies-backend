package com.bookapp.backend.application.service;

import java.util.List;
import java.util.Optional;

import com.bookapp.backend.domain.ports.out.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.bookapp.backend.domain.ports.in.IListService;
import com.bookapp.backend.domain.ports.out.IListRepository;

@Service
@RequiredArgsConstructor
public class ListUseCases implements IListService {

    private final IListRepository listRepository;
    private final IUserRepository userRepository;

    @Override
    public List<com.bookapp.backend.domain.model.list.List> getAll() {
        return listRepository.findAll();
    }

    @Override
    public Optional<com.bookapp.backend.domain.model.list.List> getById(Long id) {
        return Optional.of(
                listRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("List with id " + id + " was not found"))
        );
    }

    @Override
    public com.bookapp.backend.domain.model.list.List create(com.bookapp.backend.domain.model.list.List list) {
        Long userId = list.getUser().getId();
        ensureUserExists(userId);
        return listRepository.save(list);
    }

    @Override
    public void delete(Long id) {
        ensureListExists(id);
        listRepository.deleteById(id);
    }

    @Override
    public com.bookapp.backend.domain.model.list.List update(Long id, com.bookapp.backend.domain.model.list.List list) {
        ensureListExists(id);
        Long userId = list.getUser().getId();
        ensureUserExists(userId);
        return listRepository.update(list, id);
    }

    private void ensureListExists(Long id) {
        if (listRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException("List with id " + id + " was not found");
        }
    }

    private void ensureUserExists(Long id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException("User with id " + id + " was not found");
        }
    }

    @Override
    public List<com.bookapp.backend.domain.model.list.List> getAllListByUserId(Long id) {
        return listRepository.getAllListByUserId(id);
    }

    @Override
    public List<com.bookapp.backend.domain.model.list.List> exploreList() {
        return listRepository.exploreList();
    }
    @Override
    public Long countListsContainingBook(Long bookId) {
        return listRepository.countListsContainingBook(bookId);
    }
}