package com.bookapp.backend.domain.model.list;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.book.Book;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.util.Objects;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class BooksInList extends BaseModel {

    private final List list;
    private final Book book;

    public BooksInList(Long id, List list, Book book) {
        super(id);
        this.list = Objects.requireNonNull(list, "Liste darf nicht null sein");
        this.book = Objects.requireNonNull(book, "Buch darf nicht null sein");
    }
}
