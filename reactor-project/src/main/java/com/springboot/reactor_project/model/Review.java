package com.springboot.reactor_project.model;

import java.util.Objects;

public class Review {

    private Long reviewId;
    private Long bookId;
    private double rating;
    private String comment;

    public Review() {
    }

    public Review(Long reviewId, Long bookId, double rating, String comment) {
        this.reviewId = reviewId;
        this.bookId = bookId;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Review)) return false;
        Review that = (Review) o;
        return Double.compare(that.rating, rating) == 0 &&
                Objects.equals(reviewId, that.reviewId) &&
                Objects.equals(bookId, that.bookId) &&
                Objects.equals(comment, that.comment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reviewId, bookId, rating, comment);
    }
}