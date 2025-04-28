package com.bookapp.backend.domain.model.book;

import com.bookapp.backend.domain.model.base.BaseModel;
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
public class Comment extends BaseModel {

    private final User user;
    private final Book book;
    private final int score;
    private final String comment;

    public Comment(Long id, User user, Book book, int score, String comment) {
        super(id);
        this.user    = Objects.requireNonNull(user,    "Benutzer darf nicht null sein");
        this.book    = Objects.requireNonNull(book,    "Buch darf nicht null sein");
        if (score < 1 || score > 10) {
            throw new IllegalArgumentException("Bewertung muss zwischen 1 und 10 liegen");
        }
        this.score   = score;
        this.comment = Objects.requireNonNull(comment, "Kommentar darf nicht null sein");
    }
}
