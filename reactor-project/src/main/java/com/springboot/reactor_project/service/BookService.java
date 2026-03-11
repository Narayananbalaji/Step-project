package com.springboot.reactor_project.service;

import com.springboot.reactor_project.exception.BookNotFoundException;
import com.springboot.reactor_project.model.Book;
import com.springboot.reactor_project.model.BookInfo;
import com.springboot.reactor_project.model.Review;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Configuration
public class BookService {

    private final WebClient webClient;

    private final Map<Long, BookInfo> bookStore = new ConcurrentHashMap<>();
    private final Map<Long, List<Review>> reviewStore = new ConcurrentHashMap<>();

    private Long bookIdCounter = 1L;
    private Long reviewIdCounter = 1L;

    public BookService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080").build();
    }

    public Mono<BookInfo> createBook(BookInfo bookInfo) {

        bookInfo.setBookId(bookIdCounter++);
        bookStore.put(bookInfo.getBookId(), bookInfo);
        reviewStore.put(bookInfo.getBookId(), new ArrayList<>());

        return Mono.just(bookInfo);
    }

    public Flux<BookInfo> getAllBooks() {
        return Flux.fromIterable(bookStore.values());
    }

    public Mono<Book> getBookById(Long id) {

        Mono<BookInfo> bookInfoMono =
                Mono.justOrEmpty(bookStore.get(id))
                        .switchIfEmpty(Mono.error(
                                new BookNotFoundException("Book not found with id " + id)));

        Flux<Review> reviewFlux =
                Flux.fromIterable(reviewStore.getOrDefault(id, Collections.emptyList()));

        return bookInfoMono
                .zipWith(reviewFlux.collectList(),
                        (bookInfo, reviews) -> new Book(bookInfo, reviews));
    }

    public Mono<BookInfo> updateBook(Long id, BookInfo updatedBook) {

        return Mono.justOrEmpty(bookStore.get(id))
                .switchIfEmpty(Mono.error(
                        new BookNotFoundException("Book not found with id " + id)))
                .map(existing -> {
                    existing.setAuthor(updatedBook.getAuthor());
                    existing.setTitle(updatedBook.getTitle());
                    existing.setIsbn(updatedBook.getIsbn());
                    return existing;
                });
    }

    public Mono<Void> deleteBook(Long id) {

        return Mono.justOrEmpty(bookStore.get(id))
                .switchIfEmpty(Mono.error(
                        new BookNotFoundException("Book not found with id " + id)))
                .doOnNext(book -> {
                    bookStore.remove(id);
                    reviewStore.remove(id);
                })
                .then();
    }

    public Mono<Review> addReview(Long bookId, Review review) {

        return Mono.justOrEmpty(bookStore.get(bookId))
                .switchIfEmpty(Mono.error(
                        new BookNotFoundException("Book not found with id " + bookId)))
                .map(book -> {
                    review.setReviewId(reviewIdCounter++);
                    review.setBookId(bookId);
                    reviewStore.get(bookId).add(review);
                    return review;
                });
    }

    public Flux<Review> getReviewsByBookId(Long bookId) {

        return Mono.justOrEmpty(bookStore.get(bookId))
                .switchIfEmpty(Mono.error(
                        new BookNotFoundException("Book not found with id " + bookId)))
                .flatMapMany(book ->
                        Flux.fromIterable(reviewStore.getOrDefault(bookId, Collections.emptyList())));
    }

    public Mono<Book> getBookWithReviews(Long bookId) {
        Mono<BookInfo> bookInfoMono = webClient.get()
                .uri("/books/{id}", bookId)
                .retrieve()
                .bodyToMono(BookInfo.class);

        Mono<List<Review>> reviewsMono = webClient.get()
                .uri("/books/{id}/reviews", bookId)
                .retrieve()
                .bodyToFlux(Review.class)
                .collectList();

        return Mono.zip(bookInfoMono, reviewsMono)
                .map(tuple -> new Book(tuple.getT1(), tuple.getT2()));
    }
}
