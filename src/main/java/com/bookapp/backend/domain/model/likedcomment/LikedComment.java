package com.bookapp.backend.domain.model.likedcomment;

import com.bookapp.backend.domain.model.id.LikedCommentId;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class LikedComment {

    @EmbeddedId
    private LikedCommentId id;
}
