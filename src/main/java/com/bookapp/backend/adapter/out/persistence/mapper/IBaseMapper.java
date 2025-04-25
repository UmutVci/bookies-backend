package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.BaseDto;
import com.bookapp.backend.adapter.out.persistence.entity.BaseEntity;
import com.bookapp.backend.domain.model.BaseModel;

public interface IBaseMapper<Model extends BaseModel, Entity extends BaseEntity, Dto extends BaseDto>{

    Entity modelToEntity(Model model);
    Model entityToModel(Entity entity);
    Dto modelToDto(Model model);

}
