package com.bookapp.backend.application.service;

import com.bookapp.backend.domain.model.follower.LikedBook;
import com.bookapp.backend.domain.model.id.LikedBookId;
import com.bookapp.backend.domain.ports.in.ILikedBookService;
import com.bookapp.backend.domain.ports.out.ILikedBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LikedBookUseCases implements ILikedBookService {

    private final ILikedBookRepository likedBookRepository;

    @Override
    public List<LikedBook> getAll() {
        return likedBookRepository.findAll();
    }

    @Override
    public Optional<LikedBook> getById(LikedBookId id) {
        return likedBookRepository.findById(id);
    }

    @Override
    public LikedBook create(LikedBook likedBook) {
        return likedBookRepository.save(likedBook);
    }

    @Override
    public void delete(LikedBookId id) {
        likedBookRepository.deleteById(id);
    }

    @Override
    public LikedBook update(LikedBookId id, LikedBook likedBook) {
        throw new UnsupportedOperationException("LikedBook kann nicht aktualisiert werden.");
    }
}
