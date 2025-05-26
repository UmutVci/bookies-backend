package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class CommentResponseDTO extends BaseResponseDTO<CommentResponseDTO> {
    private Long bookId;
    private Long userId;
    private String username;
    private String bookTitle;
    private Integer score;
    private String comment;
}
