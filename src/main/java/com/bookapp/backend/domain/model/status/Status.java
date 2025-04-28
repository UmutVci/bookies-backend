package com.bookapp.backend.domain.model.status;

import com.bookapp.backend.domain.model.base.BaseModel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Status extends BaseModel {

    private String name;

    public Status(Long id, String name) {
        super(id);
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Statusname darf nicht leer sein");
        }
        this.name = name;
    }

    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Statusname darf nicht leer sein");
        }
        this.name = newName;
    }
}
