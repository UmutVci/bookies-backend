package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.FollowerRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.follow.FollowerResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.FollowerEntity;
import com.bookapp.backend.domain.model.follower.Follower;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IFollowerMapper extends IBaseMapper<Follower, FollowerEntity, FollowerRequestDTO, FollowerResponseDTO>{
    IFollowerMapper INSTANCE = Mappers.getMapper(IFollowerMapper.class);
}
