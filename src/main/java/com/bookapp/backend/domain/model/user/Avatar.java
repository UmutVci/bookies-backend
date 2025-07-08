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
public class Avatar extends BaseModel {
    private User user;
    private String avatar;
}
