package com.example.task4.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task4.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorIgnoreCase(String author);

    List<Book> findByCategoryIgnoreCase(String category);

    List<Book> findByAvailableCopiesGreaterThan(int copies);
}