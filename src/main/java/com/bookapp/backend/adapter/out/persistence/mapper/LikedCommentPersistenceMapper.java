package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.LikedCommentEntity;
import com.bookapp.backend.domain.model.id.LikedCommentId;
import com.bookapp.backend.domain.model.likedcomment.LikedComment;
import org.springframework.stereotype.Component;

@Component
public class LikedCommentPersistenceMapper {

    public LikedComment toDomain(LikedCommentEntity entity) {
        if (entity == null) return null;

        LikedComment domain = new LikedComment();
        domain.setId(new LikedCommentId(
                entity.getUser().getId(),
                entity.getComment().getId()
        ));
        return domain;
    }

    public LikedCommentEntity toEntity(LikedComment domain) {
        if (domain == null) return null;

        LikedCommentEntity entity = new LikedCommentEntity();
        entity.setId(domain.getId());
        return entity;
    }
}
