package com.bookapp.backend.domain.model.listfollow;

import com.bookapp.backend.domain.model.base.BaseModel;
import com.bookapp.backend.domain.model.id.ListFollowId;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ListFollow {

    @EmbeddedId
    private ListFollowId id;
}
