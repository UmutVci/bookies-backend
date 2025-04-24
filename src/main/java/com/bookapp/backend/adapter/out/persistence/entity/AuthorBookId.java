package com.bookapp.backend.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AuthorBookId {

    @Column(name = "author_id")
    private Long authorId;

    @Column(name = "book_id")
    private Long bookId;
}
