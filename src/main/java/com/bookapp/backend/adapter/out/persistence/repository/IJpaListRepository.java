package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.ListEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaListRepository extends IJpaBaseRepository<ListEntity, Long>{
}
