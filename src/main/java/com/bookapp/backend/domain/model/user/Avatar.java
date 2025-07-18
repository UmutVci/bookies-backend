package com.bookapp.backend.domain.model.user;

import com.bookapp.backend.domain.model.base.BaseModel;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@RequiredArgsConstructor
public class Avatar{
    private Long userId;
    private User user;
    private Long avatar;

    public Avatar(Long id, User savedUser, long l) {
        userId = id;
        user = savedUser;
        avatar = l;

    }
}
