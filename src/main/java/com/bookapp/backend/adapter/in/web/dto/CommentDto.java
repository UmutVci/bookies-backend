package com.bookapp.backend.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto extends BaseDto{
    private String username;
    private String bookTitle;
    private int score;
    private String comment;
}
