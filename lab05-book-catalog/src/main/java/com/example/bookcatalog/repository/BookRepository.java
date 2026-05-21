package com.example.bookcatalog.repository;

import com.example.bookcatalog.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {
    private final Map<Long, Book> books = new LinkedHashMap<>();
    private long nextId = 1;

    public BookRepository() {
        save(new Book(null, "Spring Boot in Action", "Craig Walls", "1617292545", 39.99, "A practical guide to Spring Boot"));
        save(new Book(null, "Clean Code", "Robert C. Martin", "0132350882", 35.99, "A handbook of agile software craftsmanship"));
        save(new Book(null, "Effective Java", "Joshua Bloch", "0134685997", 44.99, "Best practices for Java programming"));
    }

    public List<Book> findAll() { return new ArrayList<>(books.values()); }

    public Optional<Book> findById(Long id) { return Optional.ofNullable(books.get(id)); }

    public Book save(Book book) {
        if (book.getId() == null) book.setId(nextId++);
        books.put(book.getId(), book);
        return book;
    }

    public void deleteById(Long id) { books.remove(id); }

    public boolean existsById(Long id) { return books.containsKey(id); }
}
