package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.list.ListCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.list.ListResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.ListEntity;
import com.bookapp.backend.domain.model.list.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IListMapper extends IBaseMapper<List, ListEntity, ListCreateRequestDTO, ListResponseDTO> {
    IListMapper INSTANCE = Mappers.getMapper(IListMapper.class);
}
