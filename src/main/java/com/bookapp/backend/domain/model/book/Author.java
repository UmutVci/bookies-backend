package com.bookapp.backend.domain.model.book;

import com.bookapp.backend.domain.model.base.BaseModel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@SuperBuilder
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Author extends BaseModel {

    private String name;
    private String description;

    public Author(Long id, String name, String description) {
        super(id);
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Autorname darf nicht leer sein");
        }
        this.name = name;
        this.description = description == null ? "" : description;
    }

    public Author(Long id) {
        super(id);
    }


    public void updateDescription(String newDesc) {
        if (newDesc == null) {
            throw new IllegalArgumentException("Beschreibung darf nicht null sein");
        }
        this.description = newDesc;
    }
}
