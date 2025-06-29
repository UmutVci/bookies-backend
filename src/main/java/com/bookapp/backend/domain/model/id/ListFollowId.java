package com.bookapp.backend.domain.model.id;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListFollowId implements Serializable {
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "list_id")
    private Long listId;
}
