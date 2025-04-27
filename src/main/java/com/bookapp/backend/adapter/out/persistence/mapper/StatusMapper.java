package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.StatusDto;
import com.bookapp.backend.adapter.out.persistence.entity.StatusEntity;
import com.bookapp.backend.domain.model.Status;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper

public interface StatusMapper extends IBaseMapper<Status, StatusEntity, StatusDto> {
    StatusMapper INSTANCE = Mappers.getMapper(StatusMapper.class);

}
