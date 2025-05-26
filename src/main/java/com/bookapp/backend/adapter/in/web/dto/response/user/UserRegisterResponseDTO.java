package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class UserRegisterResponseDTO extends BaseResponseDTO<UserRegisterResponseDTO> {
    private Long id;
    private String username;
    private String message;
}
