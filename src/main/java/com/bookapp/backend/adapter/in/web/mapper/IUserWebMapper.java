package com.bookapp.backend.adapter.in.web.mapper;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IUserWebMapper {

    //  TODO : String encodedPassword = passwordEncoder.encode(rawPassword);
    //  TODO : Sifre model User a cevrilirken kesinlikle burada sifrelenmeli!!!
}
