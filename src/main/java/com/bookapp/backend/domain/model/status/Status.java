package com.bookapp.backend.domain.model.status;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.user.User;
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
    private User user;

    public Status(Long id, String name, User user) {
        super(id);
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Statusname darf nicht leer sein");
        }
        this.name = name;
        this.user = user;
    }

    public Status(Long id) {
        super(id);
    }

    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Statusname darf nicht leer sein");
        }
        this.name = newName;
    }
}
