package com.bookapp.backend.domain.model.likedcomment;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.id.LikedCommentId;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikedComment extends BaseModel {
    private LikedCommentId id;
}
