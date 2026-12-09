package com.example.task4.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.task4.entity.Book;
import com.example.task4.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService service;
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }
    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }
    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @RequestBody Book book) {

        return service.updateBook(id, book);
    }
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        return service.deleteBook(id);
    }

    @GetMapping("/author/{author}")
    public List<Book> getByAuthor(@PathVariable String author) {
        return service.getByAuthor(author);
    }
    @GetMapping("/category/{category}")
    public List<Book> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }
    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return service.getAvailableBooks();
    }
    @PatchMapping("/{id}/issue")
    public Book issueBook(@PathVariable Long id) {
        return service.issueBook(id);
    }

    @PatchMapping("/{id}/return")
    public Book returnBook(@PathVariable Long id) {
        return service.returnBook(id);
    }
}
