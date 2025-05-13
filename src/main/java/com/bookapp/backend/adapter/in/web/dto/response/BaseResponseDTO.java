package com.bookapp.backend.adapter.in.web.dto.response;

import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Data
public abstract class BaseResponseDTO<T extends BaseResponseDTO<T>> extends RepresentationModel<T> {
    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
