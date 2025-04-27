package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.ListDto;
import com.bookapp.backend.adapter.out.persistence.entity.ListEntity;
import com.bookapp.backend.domain.model.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper

public interface ListMapper extends IBaseMapper <List, ListEntity, ListDto> {
    ListMapper INSTANCE = Mappers.getMapper(ListMapper.class);
}
