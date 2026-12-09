package com.example.task4.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.task4.entity.Book;
import com.example.task4.repository.BookRepository;

@Repository
public class BookDAO {

    @Autowired
    private BookRepository repo;

    public Book saveBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return repo.findById(id);
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }

    public List<Book> getByAuthor(String author) {
        return repo.findByAuthorIgnoreCase(author);
    }

    public List<Book> getByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    public List<Book> getAvailableBooks() {
        return repo.findByAvailableCopiesGreaterThan(0);
    }
}