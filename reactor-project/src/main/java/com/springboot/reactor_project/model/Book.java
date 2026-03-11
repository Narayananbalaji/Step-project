package com.springboot.reactor_project.model;

import java.util.List;
import java.util.Objects;

public class Book {

    private BookInfo bookInfo;
    private List<Review> reviews;

    public Book() {

    }

    public Book(BookInfo bookInfo, List<Review> reviews) {
        this.bookInfo = bookInfo;
        this.reviews = reviews;
    }

    public BookInfo getBookInfo() {
        return bookInfo;
    }

    public void setBookInfo(BookInfo bookInfo) {
        this.bookInfo = bookInfo;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book that = (Book) o;
        return Objects.equals(bookInfo, that.bookInfo) &&
                Objects.equals(reviews, that.reviews);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookInfo, reviews);
    }
}
