package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserRegisterResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.domain.model.base.NonNegativeInteger;
import com.bookapp.backend.domain.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Component
public class IUserMapper {

    public UserEntity modelToEntity(User user) {
        UserEntity entity = new UserEntity();

        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setMail(user.getEmail() != null ? user.getEmail() : null);
        entity.setPassword(user.getPassword());
        entity.setBirthdayDate(user.getBirthdayDate());
        entity.setFollowersCount(user.getFollowersCount() != null ? user.getFollowersCount().getValue() : 0);
        entity.setFollowedPersonCount(user.getFollowingCount() != null ? user.getFollowingCount().getValue() : 0);

        return entity;
    }

    public User entityToModel(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getUsername(),
                entity.getMail(),
                entity.getPassword(),
                entity.getBirthdayDate(),
                new NonNegativeInteger(entity.getFollowersCount()),
                new NonNegativeInteger(entity.getFollowedPersonCount())
        );
    }
}