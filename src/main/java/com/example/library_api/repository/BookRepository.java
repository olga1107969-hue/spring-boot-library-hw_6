package com.example.library_api.repository;

import com.example.library_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Метод для поиска по автору (нужен для домашки)
    List<Book> findByAuthor(String author);
}