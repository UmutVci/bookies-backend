package com.bookapp.backend.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FollowerRequestDTO {
    private Long id;
    @NotNull(message = "Follower ID darf nicht null sein")
    private Long followerId;

    @NotNull(message = "Followee ID darf nicht null sein")
    private Long followedId;
}
