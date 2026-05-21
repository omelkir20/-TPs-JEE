package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthor(String author);
    Book findByIsbn(String isbn);
    List<Book> findByPriceBetween(double minPrice, double maxPrice);
    List<Book> findByRating(Integer rating);
}
