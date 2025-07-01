package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.AuthorEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.AuthorPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaAuthorRepository;
import com.bookapp.backend.domain.model.book.Author;
import com.bookapp.backend.domain.ports.out.IAuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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
    // Peter.riegler@thws.de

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
        AuthorEntity authorEntity = authorMapper.toEntity(dto);
        AuthorEntity updatedEntity = iJpaAuthorRepository.save(authorEntity);
        return authorMapper.toDomain(updatedEntity);
    }

    private Page<Author> convertToDomainPage(Page<AuthorEntity> authorEntityPage) {
        List<Author> bookList = authorEntityPage.getContent()
                .stream()
                .map(authorMapper::toDomain)
                .toList();

        Pageable pageable = authorEntityPage.getPageable();
        return new PageImpl<>(bookList, pageable, authorEntityPage.getTotalElements());
    }

    @Override
    public Page<Author> searchAuthor(String name, Pageable pageable) {
        return convertToDomainPage(iJpaAuthorRepository.findByTitleContainingIgnoreCase(name, pageable));
    }
}
