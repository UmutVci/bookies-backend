package com.bookapp.backend.domain.model.book;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.id.AuthorBookId;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)

public class AuthorBook extends BaseModel {
    private Author author;
    private Book book;

    public AuthorBook(Long id, Author author, Book book) {
        super(id);
        this.author = Objects.requireNonNull(author, "Autor darf nicht null sein");
        this.book = Objects.requireNonNull(book, "Buch darf nicht null sein");
    }
}
