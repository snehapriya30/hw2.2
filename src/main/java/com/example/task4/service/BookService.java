package com.example.task4.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.task4.dao.BookDAO;
import com.example.task4.entity.Book;

@Service
public class BookService {

    @Autowired
    private BookDAO dao;
    public Book addBook(Book book) {

        if (book.getAvailableCopies() < 0 || book.getPrice() < 0) {
            throw new RuntimeException("Price and copies cannot be negative");
        }

        book.setBookId(null);

        return dao.saveBook(book);
    }
    public List<Book> getAllBooks() {
        return dao.getAllBooks();
    }
    public Book getBookById(Long id) {

        return dao.getBookById(id)
                .orElseThrow(() ->
                    new RuntimeException("Book not found with ID: " + id));
    }

    public Book updateBook(Long id, Book book) {

        Book existing = getBookById(id);

        if (book.getAvailableCopies() < 0 || book.getPrice() < 0) {
            throw new RuntimeException("Price and copies cannot be negative");
        }

        existing.setBookName(book.getBookName());
        existing.setAuthor(book.getAuthor());
        existing.setPublisher(book.getPublisher());
        existing.setCategory(book.getCategory());
        existing.setPrice(book.getPrice());
        existing.setAvailableCopies(book.getAvailableCopies());

        return dao.saveBook(existing);
    }
    public String deleteBook(Long id) {

        getBookById(id);

        dao.deleteBook(id);

        return "Book deleted successfully";
    }
    public List<Book> getByAuthor(String author) {
        return dao.getByAuthor(author);
    }
    public List<Book> getByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return dao.getAvailableBooks();
    }
    public Book issueBook(Long id) {

        Book book = getBookById(id);

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        return dao.saveBook(book);
    }

    public Book returnBook(Long id) {

        Book book = getBookById(id);

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        return dao.saveBook(book);
    }
}