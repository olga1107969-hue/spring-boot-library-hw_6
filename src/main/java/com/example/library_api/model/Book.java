package com.example.library_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    // Мы оставляем имя переменной year для твоего кода,
    // но заставляем базу данных понимать его правильно.
    @Column(name = "\"year\"")
    private Integer year;
    private String description;

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    // Конструктор по умолчанию (обязателен для JPA)
    public Book() {
    }

    // Конструктор с параметрами (теперь с описанием!)
    public Book(String title, String author, Integer year, String description) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.description = description;
    }

    // Getters и Setters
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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
}