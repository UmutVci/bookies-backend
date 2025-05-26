package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class BooksInListResponseDTO extends BaseResponseDTO<BooksInListResponseDTO> {
    private Long bookId;
    private Long listId;
    private Long userId;
}
