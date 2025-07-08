package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.AvatarEntity;
import com.bookapp.backend.domain.model.user.Avatar;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AvatarPersistenceMapper {
    private final UserPersistenceMapper userPersistenceMapper;

    public AvatarEntity toEntity(Avatar avatar){
        AvatarEntity entity = new AvatarEntity();
        entity.setAvatar(avatar.getAvatar());
        entity.setCreatedAt(avatar.getCreatedAt());
        entity.setId(avatar.getId());
        entity.setUpdatedAt(avatar.getUpdatedAt());
        entity.setUser(userPersistenceMapper.toEntity(avatar.getUser()));
        return entity;
    }
    public Avatar toDomain(AvatarEntity entity){

        Avatar avatar = new Avatar();
        avatar.setAvatar(entity.getAvatar());
        avatar.setCreatedAt(entity.getCreatedAt());
        avatar.setId((Long) entity.getId());
        avatar.setUpdatedAt(entity.getUpdatedAt());
        avatar.setUser(userPersistenceMapper.toDomain(entity.getUser()));

        return avatar;
    }

}
