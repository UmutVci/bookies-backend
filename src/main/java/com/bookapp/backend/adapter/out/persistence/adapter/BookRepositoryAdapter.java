package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.IBookMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaBookRepository;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepositoryAdapter implements IBookRepository {
    @Autowired
    private IJpaBookRepository iJpaBookRepository;
    @Autowired
    private IBookMapper iBookMapper;

    @Override
    public List<Book> findAll() {
        return iJpaBookRepository
                .findAll()
                .stream()
                .map(iBookMapper::entityToModel)
                .toList();
    }

    @Override
    public Optional<Book> findById(Long aLong) {
        return iJpaBookRepository.findById(aLong).map(iBookMapper::entityToModel);
    }

    @Override
    public Book save(Book entity) {
        BookEntity bookEntity = iBookMapper.modelToEntity(entity);
        BookEntity savedEntity = iJpaBookRepository.save(bookEntity);
        return iBookMapper.entityToModel(savedEntity);
    }

    @Override
    public void deleteById(Long aLong) {
        iJpaBookRepository.deleteById(aLong);
    }

    @Override
    public Book update(Book dto, Long aLong) {
        // TODO: Update logic will be implemented later
        return null;
    }
}
