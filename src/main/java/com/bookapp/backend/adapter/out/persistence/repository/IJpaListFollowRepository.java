package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.ListFollowEntity;
import com.bookapp.backend.domain.model.id.ListFollowId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IJpaListFollowRepository extends JpaRepository<ListFollowEntity, ListFollowId> {
    @Query("select count(u) from ListFollowEntity u where u.list = :listId")
    Long countById_ListId(@Param("listId") Long listId);

    boolean existsById(ListFollowId id);
}
