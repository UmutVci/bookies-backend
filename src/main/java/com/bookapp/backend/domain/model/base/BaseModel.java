package com.bookapp.backend.domain.model.base;

public abstract class BaseModel {
    private final Long id;

    protected BaseModel(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}