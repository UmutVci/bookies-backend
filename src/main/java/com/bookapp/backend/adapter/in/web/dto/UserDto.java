package com.bookapp.backend.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UserDto extends BaseDto{
    private String username;
    private int followersCount;
    private int followingCount;

}
