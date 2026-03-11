package com.springboot.reactor_project.model;

import java.util.Objects;

public class BookInfo {

    private Long bookId;
    private String author;
    private String title;
    private String isbn;

    public BookInfo() {
    }

    public BookInfo(Long bookId, String author, String title, String isbn) {
        this.bookId = bookId;
        this.author = author;
        this.title = title;
        this.isbn = isbn;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookInfo)) return false;
        BookInfo that = (BookInfo) o;
        return Objects.equals(bookId, that.bookId) &&
                Objects.equals(author, that.author) &&
                Objects.equals(title, that.title) &&
                Objects.equals(isbn, that.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId, author, title, isbn);
    }
}
