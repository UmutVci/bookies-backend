package com.bookapp.backend.domain.model.listfollow;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.id.ListFollowId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListFollow extends BaseModel {
    private ListFollowId id;
}
