package com.bookapp.backend.domain.model.base;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class BaseModel {
    protected final Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    protected BaseModel(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}