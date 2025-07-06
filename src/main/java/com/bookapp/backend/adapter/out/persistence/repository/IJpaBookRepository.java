package com.bookapp.backend.adapter.out.persistence.repository;

import com.bookapp.backend.adapter.out.persistence.entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IJpaBookRepository extends IJpaBaseRepository<BookEntity, Long>{
    Page<BookEntity> findAll(Pageable pageable);
    @Query("SELECT b FROM BookEntity b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<BookEntity> findByTitleContainingIgnoreCase(@Param("keyword")String title,  Pageable pageable);
    @Query(value = """
    SELECT
        b.id,
        b.title,
        COUNT(DISTINCT r.id) * 2 +
        COUNT(DISTINCT rl.id) * 3 +
        COUNT(DISTINCT bl.id) * 1.5 +
        AVG(r.rating) * 2 AS popularity_score
    FROM book b
    LEFT JOIN review r ON r.book_id = b.id AND r.created_at > NOW() - INTERVAL 7 DAY
    LEFT JOIN review_like rl ON rl.review_id = r.id AND rl.created_at > NOW() - INTERVAL 7 DAY
    LEFT JOIN book_list bl ON bl.book_id = b.id AND bl.created_at > NOW() - INTERVAL 7 DAY
    GROUP BY b.id
    ORDER BY popularity_score DESC
    LIMIT 10
    """, nativeQuery = true)
    List<BookEntity> popularBooks();

}
