package com.bookapp;

import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class UserEntityTest {

    @Test
    void testBuilderAndGetters() {
        LocalDate birthDate = LocalDate.of(2000, 1, 1);
        UserEntity user = UserEntity.builder()
                .id(1L)
                .username("testuser")
                .mail("test@mail.com")
                .password("securePass123")
                .birthdayDate(birthDate)
                .followersCount(100)
                .followedPersonCount(50)
                .build();

        assertThat(user.getId()).isEqualTo(1L);
        assertThat(user.getUsername()).isEqualTo("testuser");
        assertThat(user.getMail()).isEqualTo("test@mail.com");
        assertThat(user.getPassword()).isEqualTo("securePass123");
        assertThat(user.getBirthdayDate()).isEqualTo(birthDate);
        assertThat(user.getFollowersCount()).isEqualTo(100);
        assertThat(user.getFollowedPersonCount()).isEqualTo(50);
    }

    @Test
    void testSettersAndGetters() {
        UserEntity user = new UserEntity();
        user.setId(2L);
        user.setUsername("setterUser");
        user.setMail("setter@mail.com");
        user.setPassword("pass123");
        user.setBirthdayDate(LocalDate.of(1999, 5, 5));
        user.setFollowersCount(10);
        user.setFollowedPersonCount(5);

        assertThat(user.getId()).isEqualTo(2L);
        assertThat(user.getUsername()).isEqualTo("setterUser");
        assertThat(user.getMail()).isEqualTo("setter@mail.com");
        assertThat(user.getPassword()).isEqualTo("pass123");
        assertThat(user.getBirthdayDate()).isEqualTo(LocalDate.of(1999, 5, 5));
        assertThat(user.getFollowersCount()).isEqualTo(10);
        assertThat(user.getFollowedPersonCount()).isEqualTo(5);
    }

    @Test
    void testEqualsAndHashCode() {
        UserEntity user1 = UserEntity.builder()
                .id(3L)
                .username("same")
                .mail("same@mail.com")
                .build();

        UserEntity user2 = UserEntity.builder()
                .id(3L)
                .username("same")
                .mail("same@mail.com")
                .build();

        assertThat(user1).isEqualTo(user2);
        assertThat(user1.hashCode()).isEqualTo(user2.hashCode());
    }

    @Test
    void testToString() {
        UserEntity user = UserEntity.builder()
                .id(4L)
                .username("printme")
                .build();

        String result = user.toString();
        assertThat(result).contains("printme");
    }
}