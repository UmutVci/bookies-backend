package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.ListEntity;
import com.bookapp.backend.domain.model.list.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ListPersistenceMapper {

    private final UserPersistenceMapper userMapper;

    public List toDomain(ListEntity entity) {
        if (entity == null) return null;
        return new List(
                entity.getId(),
                userMapper.toDomain(entity.getUser()),
                entity.getListName()
        );
    }

    public ListEntity toEntity(List domain) {
        if (domain == null) return null;
        ListEntity entity = new ListEntity();
        entity.setId(domain.getId());
        entity.setUser(userMapper.toEntity(domain.getUser()));
        entity.setListName(domain.getName());
        return entity;
    }
}
