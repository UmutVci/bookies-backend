package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.status.StatusRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.status.StatusResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.StatusEntity;
import com.bookapp.backend.domain.model.status.Status;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IStatusMapper extends IBaseMapper<Status, StatusEntity, StatusRequestDTO, StatusResponseDTO> {
    IStatusMapper INSTANCE = Mappers.getMapper(IStatusMapper.class);

}
