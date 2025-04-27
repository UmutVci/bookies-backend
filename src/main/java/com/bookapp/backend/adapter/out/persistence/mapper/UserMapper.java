package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.domain.model.User;
import com.bookapp.backend.adapter.in.web.dto.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper

public interface UserMapper extends IBaseMapper <User, UserEntity,UserDto> {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

}
