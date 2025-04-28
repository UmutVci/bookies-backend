package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.BaseEntity;
import com.bookapp.backend.domain.model.base.BaseModel;

public interface IBaseMapper<Model extends BaseModel, Entity extends BaseEntity, RequestDto, ResponseDto> {

    Entity modelToEntity(Model model);

    Model entityToModel(Entity entity);

    ResponseDto modelToResponseDto(Model model);

    Model requestDtoToModel(RequestDto requestDto);
}