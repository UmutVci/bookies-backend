package com.bookapp.backend.adapter.out.persistence.adapter;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.adapter.out.persistence.mapper.BookPersistenceMapper;
import com.bookapp.backend.adapter.out.persistence.repository.IJpaBookRepository;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.out.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BookRepositoryAdapter implements IBookRepository {

    private final IJpaBookRepository iJpaBookRepository;
    private final BookPersistenceMapper bookMapper;

    @Override
    public List<Book> findAll() {
        return iJpaBookRepository
                .findAll()
                .stream()
                .map(bookMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Book> findById(Long aLong) {
        return iJpaBookRepository.findById(aLong).map(bookMapper::toDomain);
    }

    @Override
    public Book save(Book entity) {
        BookEntity bookEntity = bookMapper.toEntity(entity);
        BookEntity savedEntity = iJpaBookRepository.save(bookEntity);
        return bookMapper.toDomain(savedEntity);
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
