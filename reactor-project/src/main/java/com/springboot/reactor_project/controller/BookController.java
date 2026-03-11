package com.springboot.reactor_project.controller;

import com.springboot.reactor_project.model.Book;
import com.springboot.reactor_project.model.BookInfo;
import com.springboot.reactor_project.model.Review;
import com.springboot.reactor_project.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Mono<ResponseEntity<BookInfo>> createBook(@RequestBody BookInfo bookInfo) {
        return bookService.createBook(bookInfo)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    public Flux<BookInfo> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Book>> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<BookInfo>> updateBook(@PathVariable Long id, @RequestBody BookInfo updatedBook) {
        return bookService.updateBook(id, updatedBook)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Object>> deleteBook(@PathVariable Long id) {
        return bookService.deleteBook(id)
                .thenReturn(ResponseEntity.noContent().build())
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @PostMapping("/{id}/reviews")
    public Mono<ResponseEntity<Review>> addReview(@PathVariable Long id, @RequestBody Review review) {
        return bookService.addReview(id, review)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }

    @GetMapping("/{id}/reviews")
    public Flux<Review> getReviewsByBookId(@PathVariable Long id) {
        return bookService.getReviewsByBookId(id);
    }

    @GetMapping("/{id}/with-reviews")
    public Mono<ResponseEntity<Book>> getBookWithReviews(@PathVariable Long id) {
        return bookService.getBookWithReviews(id)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().build()));
    }
}