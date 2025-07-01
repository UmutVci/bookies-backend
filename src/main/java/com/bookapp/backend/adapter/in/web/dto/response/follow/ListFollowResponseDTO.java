package com.bookapp.backend.adapter.in.web.dto.response.follow;

import com.bookapp.backend.adapter.in.web.dto.response.common.BaseResponseDTO;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListFollowResponseDTO extends BaseResponseDTO<ListFollowResponseDTO> {
    private Long userId;
    private Long listId;
}
