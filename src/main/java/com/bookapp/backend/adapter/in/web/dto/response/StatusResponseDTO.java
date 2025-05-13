package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;

@Data
public class StatusResponseDTO extends BaseResponseDTO<StatusResponseDTO> {
    private String status;
    private Long userId;
    private String username;
}
