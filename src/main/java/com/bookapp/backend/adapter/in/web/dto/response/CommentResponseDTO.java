package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.model.book.Comment;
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
