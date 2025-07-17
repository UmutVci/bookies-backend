package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import com.bookapp.backend.domain.model.book.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBookRepository extends IBaseRepository<Book, Long>{
    Page<Book> findAll(Pageable pageable);

    Page<Book> searchBook(String keyword, Pageable pageable);

    Page<Book> findByGenreAndLanguage(String genre, String language, Pageable pageable);

    long count();

    void saveAll(List<Book> books);

    List<String> findAllGenres();

    List<String> findAllLanguages();

}
