package com.bookapp.backend.domain.model.user;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.base.NonNegativeInteger;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class User extends BaseModel {

    private final String username;
    private final Email email;
    private final Password password;
    private final LocalDate birthdayDate;
    private NonNegativeInteger followersCount = new NonNegativeInteger(0);
    private NonNegativeInteger followingCount = new NonNegativeInteger(0);

    public User(Long id,
                String username,
                String email,
                String password,
                LocalDate birthdayDate) {
        super(id);
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Benutzername darf nicht leer sein");
        }
        this.username = username;

        this.email = new Email(email);
        this.password = new Password(password);

        if (birthdayDate == null || birthdayDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Geburtsdatum muss in der Vergangenheit liegen");
        }
        this.birthdayDate = birthdayDate;
    }

    public void follow(User other) {
        if (other == null) {
            throw new IllegalArgumentException("Zu verfolgender Benutzer muss angegeben werden");
        }
        if (this.equals(other)) {
            throw new IllegalStateException("Sie können sich nicht selbst folgen");
        }
        this.followingCount = this.followingCount.increment();
        other.followersCount = other.followersCount.increment();
    }

    public void unfollow(User other) {
        if (other == null) {
            throw new IllegalArgumentException("Zu entfolgender Benutzer muss angegeben werden");
        }
        if (this.equals(other)) {
            throw new IllegalStateException("Sie können Ihre eigene Verfolgung nicht aufgeben");
        }
        this.followingCount = this.followingCount.decrement();
        other.followersCount = other.followersCount.decrement();
    }
}
