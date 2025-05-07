package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.UserRegisterRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.UserResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import com.bookapp.backend.domain.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IUserMapper extends IBaseMapper<User, UserEntity, UserRegisterRequestDTO, UserResponseDTO> {
    IUserMapper INSTANCE = Mappers.getMapper(IUserMapper.class);

}
