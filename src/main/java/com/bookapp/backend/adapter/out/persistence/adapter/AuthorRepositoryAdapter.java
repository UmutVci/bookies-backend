package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaAuthorRepository;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AuthorRepositoryAdapter implements IAuthorRepository {

    private final IJpaAuthorRepository iJpaAuthorRepository;
    private final AuthorPersistenceMapper authorMapper;

    @Override
    public List<Author> findAll() {
        return iJpaAuthorRepository
                .findAll()
                .stream()
                .map(authorMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Author> findById(Long aLong) {
        return iJpaAuthorRepository.findById(aLong).map(authorMapper::toDomain);
    }

    @Override
    public Author save(Author entity) {
        AuthorEntity authorEntity = authorMapper.toEntity(entity);
        AuthorEntity savedEntity = iJpaAuthorRepository.save(authorEntity);
        return authorMapper.toDomain(savedEntity);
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
