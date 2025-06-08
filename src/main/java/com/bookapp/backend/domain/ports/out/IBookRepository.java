package com.bookapp.backend.domain.ports.out;

import com.bookapp.backend.domain.model.book.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBookRepository extends IBaseRepository<Book, Long>{
    Page<Book> findAll(Pageable pageable);
}
