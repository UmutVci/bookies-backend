package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.ListFollowEntity;
import com.bookapp.backend.domain.model.id.ListFollowId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaListFollowRepository extends JpaRepository<ListFollowEntity, ListFollowId> {
    Long countById_ListId(Long listId);

    boolean existsById(ListFollowId id);
}
