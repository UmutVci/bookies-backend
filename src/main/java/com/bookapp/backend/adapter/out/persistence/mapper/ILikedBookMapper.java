package com.bookapp.backend.adapter.out.persistence.mapper;

import com.bookapp.backend.adapter.in.web.dto.request.follow.LikedBookRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.LikedBookResponseDTO;
import com.bookapp.backend.adapter.out.persistence.entity.LikedBookEntity;
import com.bookapp.backend.domain.model.follower.LikedBook;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ILikedBookMapper extends IBaseMapper<LikedBook, LikedBookEntity, LikedBookRequestDTO, LikedBookResponseDTO>{
    ILikedBookMapper INSTANCE = Mappers.getMapper(ILikedBookMapper.class);
}
