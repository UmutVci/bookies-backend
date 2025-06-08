package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.book.BookCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.request.book.BookUpdateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.book.BookResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.BookWebMapper;
import com.bookapp.backend.domain.model.book.Book;
import com.bookapp.backend.domain.ports.in.IBookService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping(value = "/api/books", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class BookController {

    private final IBookService bookService;
    private final BookWebMapper bookWebMapper;

    @GetMapping
    public ResponseEntity<CollectionModel<BookResponseDTO>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {

        Page<Book> bookPage = bookService.getBooksPaging(page, size);
        List<BookResponseDTO> responseList = bookPage.getContent().stream()
                .map(bookWebMapper::toResponseDto)
                .peek(dto -> {
                    dto.add(linkTo(methodOn(BookController.class).getBookById(dto.getId())).withSelfRel());
                    dto.add(linkTo(methodOn(BookController.class).updateBook(dto.getId(), null)).withRel("update"));
                    dto.add(linkTo(methodOn(BookController.class).deleteBook(dto.getId())).withRel("delete"));
                })
                .collect(Collectors.toList());

        CollectionModel<BookResponseDTO> collectionModel = CollectionModel.of(responseList);

        collectionModel.add(linkTo(methodOn(BookController.class)
                .getAllBooks(page, size)).withSelfRel());

        if (bookPage.hasPrevious()) {
            collectionModel.add(linkTo(methodOn(BookController.class)
                    .getAllBooks(page - 1, size)).withRel("prev"));
        }

        if (bookPage.hasNext()) {
            collectionModel.add(linkTo(methodOn(BookController.class)
                    .getAllBooks(page + 1, size)).withRel("next"));
        }

        collectionModel.add(linkTo(methodOn(BookController.class)
                .getAllBooks(0, size)).withRel("first"));

        collectionModel.add(linkTo(methodOn(BookController.class)
                .getAllBooks(bookPage.getTotalPages() - 1, size)).withRel("last"));

        return ResponseEntity.ok(collectionModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> getBookById(@PathVariable Long id) {
        Book book = bookService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book with id " + id + " not found"));

        BookResponseDTO dto = bookWebMapper.toResponseDto(book);
        dto.add(linkTo(methodOn(BookController.class).getBookById(id)).withSelfRel());
        dto.add(linkTo(methodOn(BookController.class).updateBook(id, null)).withRel("update"));
        dto.add(linkTo(methodOn(BookController.class).deleteBook(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<BookResponseDTO> createBook(@Valid @RequestBody BookCreateRequestDTO requestDTO) {
        Book createdBook = bookService.create(bookWebMapper.toDomain(requestDTO));
        BookResponseDTO dto = bookWebMapper.toResponseDto(createdBook);

        dto.add(linkTo(methodOn(BookController.class).getBookById(createdBook.getId())).withSelfRel());
        dto.add(linkTo(methodOn(BookController.class).updateBook(createdBook.getId(), null)).withRel("update"));
        dto.add(linkTo(methodOn(BookController.class).deleteBook(createdBook.getId())).withRel("delete"));

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(@PathVariable Long id,
                                                      @Valid @RequestBody BookUpdateRequestDTO requestDTO) {
        Book updatedBook = bookWebMapper.toDomain(requestDTO);
        updatedBook.setId(id); //gerekli çünkü DTO’da id yok burada sonrasında IBaseServicete fonksiyon düzenlenebilir genel hepsi için geçerli bu

        Book result = bookService.update(id, updatedBook);
        BookResponseDTO dto = bookWebMapper.toResponseDto(result);

        dto.add(linkTo(methodOn(BookController.class).getBookById(id)).withSelfRel());
        dto.add(linkTo(methodOn(BookController.class).updateBook(id, null)).withRel("update"));
        dto.add(linkTo(methodOn(BookController.class).deleteBook(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.getById(id).ifPresentOrElse(
                book -> bookService.delete(id),
                () -> {
                    throw new EntityNotFoundException("Book with id " + id + " not found");
                }
        );
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/search/{keyword}")
    public ResponseEntity<CollectionModel<BookResponseDTO>> searchBook(@PathVariable String keyword,
                                                                       @RequestParam(defaultValue = "0") int page,
                                                                       @RequestParam(defaultValue = "12") int size) {

        Page<Book> bookPage = bookService.searchBook(keyword, page, size);

        List<BookResponseDTO> responseList = bookPage.getContent().stream()
                .map(bookWebMapper::toResponseDto)
                .peek(dto -> {
                    dto.add(linkTo(methodOn(BookController.class).getBookById(dto.getId())).withSelfRel());
                    dto.add(linkTo(methodOn(BookController.class).updateBook(dto.getId(), null)).withRel("update"));
                    dto.add(linkTo(methodOn(BookController.class).deleteBook(dto.getId())).withRel("delete"));
                })
                .collect(Collectors.toList());

        CollectionModel<BookResponseDTO> collectionModel = CollectionModel.of(responseList);

        collectionModel.add(linkTo(methodOn(BookController.class)
                .searchBook(keyword, page, size)).withSelfRel());

        if (bookPage.hasPrevious()) {
            collectionModel.add(linkTo(methodOn(BookController.class)
                    .searchBook(keyword, page - 1, size)).withRel("prev"));
        }

        if (bookPage.hasNext()) {
            collectionModel.add(linkTo(methodOn(BookController.class)
                    .searchBook(keyword, page + 1, size)).withRel("next"));
        }

        collectionModel.add(linkTo(methodOn(BookController.class)
                .searchBook(keyword, 0, size)).withRel("first"));

        collectionModel.add(linkTo(methodOn(BookController.class)
                .searchBook(keyword, bookPage.getTotalPages() - 1, size)).withRel("last"));

        return ResponseEntity.ok(collectionModel);
    }

}
