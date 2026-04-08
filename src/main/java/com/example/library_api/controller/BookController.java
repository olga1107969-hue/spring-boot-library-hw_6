package com.example.library_api.controller;

import com.example.library_api.model.Book;
import com.example.library_api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookService.getBookById(id);
        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        // Проверка на пустые поля (Задание 1)
        if (book.getTitle() == null || book.getTitle().isBlank() ||
                book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new RuntimeException("Ошибка: Название и автор должны быть заполнены!");
        }
        return bookService.saveBook(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (bookService.getBookById(id).isPresent()) {
            bookService.deleteBook(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Поиск по автору (Задание 2)
    @GetMapping("/search")
    public List<Book> searchByAuthor(@RequestParam String author) {
        return bookService.getBooksByAuthor(author);
    }
}