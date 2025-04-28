package com.bookapp.backend.domain.model.status;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.user.User;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.util.Objects;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class BooksStatus extends BaseModel {

    private final User user;
    private final Book book;
    private final Status status;

    public BooksStatus(Long id, User user, Book book, Status status) {
        super(id);
        this.user = Objects.requireNonNull(user, "Benutzer darf nicht null sein");
        this.book = Objects.requireNonNull(book, "Buch darf nicht null sein");
        this.status = Objects.requireNonNull(status, "Status darf nicht null sein");
    }
}
