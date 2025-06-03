package com.bookapp.backend.domain.model.base;

import com.bookapp.backend.domain.model.id.AuthorBookId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseModel {
    protected Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    protected BaseModel(Long id) {
        this.id = id;
    }


}