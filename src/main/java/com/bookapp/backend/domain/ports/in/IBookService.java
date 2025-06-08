package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.book.Book;
import org.springframework.data.domain.Page;

public interface IBookService extends IBaseService<Book, Long> {
    public Page<Book> getBooksPaging(int page, int size);
}
