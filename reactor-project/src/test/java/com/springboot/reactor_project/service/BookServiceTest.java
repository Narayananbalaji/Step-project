package com.springboot.reactor_project.service;

import com.springboot.reactor_project.exception.BookNotFoundException;
import com.springboot.reactor_project.model.BookInfo;
import com.springboot.reactor_project.model.Review;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.test.StepVerifier;


class BookServiceTest {

    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookService(WebClient.builder());
    }

    @Test
    void createBook() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        bookInfo.setAuthor("Author");
        bookInfo.setIsbn("123");

        StepVerifier.create(bookService.createBook(bookInfo))
                .expectNextMatches(b -> b.getBookId() != null && b.getTitle().equals("Test"))
                .verifyComplete();
    }

    @Test
    void getAllBooks() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        bookService.createBook(bookInfo).block();

        StepVerifier.create(bookService.getAllBooks())
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    void getBookById() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        BookInfo saved = bookService.createBook(bookInfo).block();

        StepVerifier.create(bookService.getBookById(saved.getBookId()))
                .expectNextMatches(book -> book.getBookInfo().getTitle().equals("Test"))
                .verifyComplete();
    }

    @Test
    void getBookById_notFound() {
        StepVerifier.create(bookService.getBookById(999L))
                .expectError(BookNotFoundException.class)
                .verify();
    }

    @Test
    void updateBook() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Old");
        BookInfo saved = bookService.createBook(bookInfo).block();

        BookInfo updated = new BookInfo();
        updated.setTitle("New");
        updated.setAuthor("A");
        updated.setIsbn("X");

        StepVerifier.create(bookService.updateBook(saved.getBookId(), updated))
                .expectNextMatches(b -> b.getTitle().equals("New"))
                .verifyComplete();
    }

    @Test
    void updateBook_notFound() {
        BookInfo updated = new BookInfo();
        updated.setTitle("New");
        StepVerifier.create(bookService.updateBook(999L, updated))
                .expectError(BookNotFoundException.class)
                .verify();
    }

    @Test
    void deleteBook() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        BookInfo saved = bookService.createBook(bookInfo).block();

        StepVerifier.create(bookService.deleteBook(saved.getBookId()))
                .verifyComplete();

        StepVerifier.create(bookService.getBookById(saved.getBookId()))
                .expectError(BookNotFoundException.class)
                .verify();
    }

    @Test
    void deleteBook_notFound() {
        StepVerifier.create(bookService.deleteBook(999L))
                .expectError(BookNotFoundException.class)
                .verify();
    }

    @Test
    void addReview() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        BookInfo saved = bookService.createBook(bookInfo).block();

        Review review = new Review();
        review.setComment("Great!");

        StepVerifier.create(bookService.addReview(saved.getBookId(), review))
                .expectNextMatches(r -> r.getReviewId() != null && r.getComment().equals("Great!"))
                .verifyComplete();
    }

    @Test
    void addReview_notFound() {
        Review review = new Review();
        review.setComment("Great!");
        StepVerifier.create(bookService.addReview(999L, review))
                .expectError(BookNotFoundException.class)
                .verify();
    }

    @Test
    void getReviewsByBookId() {
        BookInfo bookInfo = new BookInfo();
        bookInfo.setTitle("Test");
        BookInfo saved = bookService.createBook(bookInfo).block();

        Review review = new Review();
        review.setComment("Nice");
        bookService.addReview(saved.getBookId(), review).block();

        StepVerifier.create(bookService.getReviewsByBookId(saved.getBookId()))
                .expectNextMatches(r -> r.getComment().equals("Nice"))
                .verifyComplete();
    }

    @Test
    void getReviewsByBookId_notFound() {
        StepVerifier.create(bookService.getReviewsByBookId(999L))
                .expectError(BookNotFoundException.class)
                .verify();
    }
}