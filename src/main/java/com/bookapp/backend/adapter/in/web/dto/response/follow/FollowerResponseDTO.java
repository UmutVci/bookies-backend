package com.bookapp.backend.adapter.in.web.dto.response;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.Data;

@Data
public class FollowerResponseDTO extends BaseResponseDTO<FollowerResponseDTO> {
    private Long followerId;
    private Long followedPersonId;
}
