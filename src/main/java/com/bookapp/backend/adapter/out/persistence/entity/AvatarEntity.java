package com.bookapp.backend.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AvatarEntity{

    @Id
    private Long userId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @MapsId
    private UserEntity user;
    private Long avatar;

}
