package com.bookapp.backend.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
/*
@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder

public class AuthorEntity extends BaseEntity<Long> {

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = AuthorBookEntity.class)
    private List<AuthorBookEntity> authoredBooks = new ArrayList<>();
}

 */
