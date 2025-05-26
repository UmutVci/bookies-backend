package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class ListResponseDTO extends BaseResponseDTO<ListResponseDTO> {
    private String name;
    private String ownerUsername;
    private Long userId;
}
