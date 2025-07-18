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
        entity.setUserId(avatar.getUserId());
        entity.setUser(userPersistenceMapper.toEntity(avatar.getUser()));
        entity.setAvatar(avatar.getAvatar());
        return entity;
    }
    public Avatar toDomain(AvatarEntity entity){

        Avatar avatar = new Avatar();
        avatar.setUser(userPersistenceMapper.toDomain(entity.getUser()));
        avatar.setUserId(entity.getUserId());
        avatar.setAvatar(entity.getAvatar());

        return avatar;
    }

}
