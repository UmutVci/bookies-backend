package com.bookapp.backend.application.config;

import com.bookapp.backend.application.service.*;
import com.bookapp.backend.domain.model.book.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;

@Component
@RequiredArgsConstructor
public class PopularBooksComparator implements Comparator<Book> {
    private final CommentUseCases commentService;
    private final LikedBookUseCases likedBookService;
    private final LikedCommentUseCases likedCommentService;
    private final ListFollowUseCases listFollowUseCases;
    private final ListUseCases listUseCases;
    @Override
    public int compare(Book o1, Book o2) {
        return 0;
    }
}
