package com.bookapp.backend.domain.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class BaseModel {
    private final Long id;

    protected BaseModel(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}