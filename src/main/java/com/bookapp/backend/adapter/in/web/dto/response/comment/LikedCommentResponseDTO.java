package com.bookapp.backend.adapter.in.web.dto.response.comment;

import com.bookapp.backend.adapter.in.web.dto.response.user.UserShortResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikedCommentResponseDTO {
    private UserShortResponseDTO userId;
    private CommentShortResponseDTO commentId;
}
