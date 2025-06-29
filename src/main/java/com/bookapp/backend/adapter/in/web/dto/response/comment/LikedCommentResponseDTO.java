package com.bookapp.backend.adapter.in.web.dto.response.comment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikedCommentResponseDTO {
    private Long userId;
    private Long commentId;
}
