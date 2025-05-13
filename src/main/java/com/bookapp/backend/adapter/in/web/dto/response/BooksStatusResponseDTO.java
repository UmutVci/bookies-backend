package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.domain.model.status.BooksStatus;
import lombok.Data;

@Data
public class BooksStatusResponseDTO extends BaseResponseDTO<BooksStatusResponseDTO> {
    private Long userId;
    private Long bookId;
    private String statusName;
}
