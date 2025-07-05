package com.bookapp.backend.adapter.out.persistence.entity;


import com.fasterxml.jackson.databind.ser.Serializers;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder

public class BookEntity extends BaseEntity<Long> {

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(name = "publisher")
    private String publisher;

    private String description;

    private String coverImageUrl;

    private Integer pageCount;

    private Integer publishedYear;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = AuthorBookEntity.class)
    private List<AuthorBookEntity> bookAuthors = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private AuthorEntity author;

}
