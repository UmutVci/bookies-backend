package com.bookapp.backend.domain.model.book;

import com.bookapp.backend.domain.model.base.BaseModel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Book extends BaseModel {
    private Author author;
    private String title;
    private String isbn;

    public Book(Long id, String title, String isbn, Author author) {
        super(id);
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Buchtitel darf nicht leer sein");
        }
        this.title = title;

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN darf nicht leer sein");
        }
        this.isbn = isbn;
        this.author = author;
    }

    public Book(Long id) {
        super(id);
    }
}
