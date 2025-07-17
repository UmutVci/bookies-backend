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

    Page<BookEntity> findByGenreAndLanguage(String genre, String language, Pageable pageable);

    @Query("SELECT count(b) FROM BookEntity b")
    long count();

    @Query("SELECT distinct(b.genre) from BookEntity b")
    List<String> findAllGenres();

    @Query("SELECT distinct(b.language) from BookEntity b")
    List<String> findAllLanguages();


}
