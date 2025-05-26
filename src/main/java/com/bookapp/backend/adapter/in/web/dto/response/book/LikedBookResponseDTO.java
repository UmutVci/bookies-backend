package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class LikedBookResponseDTO extends BaseResponseDTO<LikedBookResponseDTO> {
    private Long userId;
    private Long bookId;
}
