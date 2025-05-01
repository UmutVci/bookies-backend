package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IAuthorMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaAuthorRepository;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorRepositoryAdapter implements IAuthorRepository {
    @Autowired
    IJpaAuthorRepository iJpaAuthorRepository;
    @Autowired
    IAuthorMapper iAuthorMapper;

    @Override
    public List<Author> findAll() {
        return iJpaAuthorRepository
                .findAll()
                .stream()
                .map(iAuthorMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<Author> findById(Long aLong) {
        return iJpaAuthorRepository.findById(aLong).map(iAuthorMapper::entityToModel);
    }

    @Override
    public Author save(Author entity) {
        AuthorEntity authorEntity = iAuthorMapper.modelToEntity(entity);
        AuthorEntity savedEntity = iJpaAuthorRepository.save(authorEntity);
        return iAuthorMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaAuthorRepository.deleteById(aLong);
    }

    @Override
    public Author update(Author dto, Long aLong) {
        // TODO: Update code will be added later
        return null;
    }
}
