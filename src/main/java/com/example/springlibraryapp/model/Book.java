package com.example.springlibraryapp.model;

public class Book {
    private Long id;
    private String title;
    private Author author;
    private Category category;

    public Book() {
    }

    public Book(Long id, String title, Author author, Category category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Book{" +
               "id=" + id +
               ", title=\'" + title + "\'" +
               ", author=" + author +
               ", category=" + category +
               "}";
    }
}
