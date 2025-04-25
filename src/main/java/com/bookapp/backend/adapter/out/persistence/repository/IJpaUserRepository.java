package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.UserEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaUserRepository extends IJpaBaseRepository<UserEntity, Long>{
}
