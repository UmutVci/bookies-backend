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
                                      b.isbn,
                                      b.title,
                                      b.publisher,
                                      b.description,
                                      b.cover_image_url,
                                      b.page_count,
                                      b.published_year,
                                      b.author,
                                      b.created_at,
                                      b.updated_at,
        COUNT(DISTINCT r.id) * 2 +
        COUNT(DISTINCT rl.user_id) * 3 +
        COUNT(DISTINCT bl.book_id) * 1.5 +
        COALESCE(AVG(r.score), 0) * 2 AS popularity_score
    FROM books b
    LEFT JOIN comments r ON r.book_id = b.id AND r.created_at > NOW() - INTERVAL '7 days'
    LEFT JOIN liked_comments rl ON rl.comment_id = r.id
    LEFT JOIN books_in_list bl ON bl.book_id = b.id
            GROUP BY
                                         b.id,
                                                        b.isbn,
                                                        b.title,
                                                        b.publisher,
                                                        b.description,
                                                        b.cover_image_url,
                                                        b.page_count,
                                                        b.published_year,
                                                        b.author,
                                                        b.created_at,
                                                        b.updated_at
    ORDER BY popularity_score DESC
    LIMIT 12
    """, nativeQuery = true)
    List<BookEntity> popularBooks();

}
