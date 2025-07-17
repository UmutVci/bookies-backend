package com.bookapp.backend.domain.ports.in;

import com.bookapp.backend.domain.model.book.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBookService extends IBaseService<Book, Long> {
    Page<Book> getBooksPaging(int page, int size);

    Page<Book> searchBook(String keyword, int page, int size);

    List<Book> getPopularBooks();

    Page<Book> findByGenreAndLanguage(String genre, String language, int page, int size);

    List<String> getGenresFromAllBooks();

    List<String> getLanguagesFromAllBooks();

}
