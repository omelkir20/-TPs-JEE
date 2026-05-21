package com.example.bookcatalog.service;

import com.example.bookcatalog.exception.BookNotFoundException;
import com.example.bookcatalog.model.Book;
import com.example.bookcatalog.repository.BookRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) { this.repository = repository; }

    @Cacheable(value = "books")
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() { return repository.findAll(); }

    @Cacheable(value = "books", key = "#id")
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    @Cacheable(value = "booksByCategory", key = "#category")
    @Transactional(readOnly = true)
    public List<Book> getBooksByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    @Cacheable(value = "booksByTitle", key = "#title")
    @Transactional(readOnly = true)
    public List<Book> getBooksByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    @Cacheable(value = "booksByAuthor", key = "#author")
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }

    @CachePut(value = "books", key = "#result.id")
    @CacheEvict(value = {"booksByTitle", "booksByAuthor", "booksByCategory"}, allEntries = true)
    @Transactional
    public Book createBook(Book book) { return repository.save(book); }

    @Caching(
        put = { @CachePut(value = "books", key = "#id") },
        evict = {
            @CacheEvict(value = "booksByTitle", allEntries = true),
            @CacheEvict(value = "booksByAuthor", allEntries = true),
            @CacheEvict(value = "booksByCategory", allEntries = true)
        }
    )
    @Transactional
    public Book updateBook(Long id, Book details) {
        Book book = getBookById(id);
        book.setTitle(details.getTitle());
        book.setAuthor(details.getAuthor());
        book.setIsbn(details.getIsbn());
        book.setPrice(details.getPrice());
        book.setDescription(details.getDescription());
        book.setPublicationDate(details.getPublicationDate());
        book.setCategory(details.getCategory());
        return repository.save(book);
    }

    @Caching(evict = {
        @CacheEvict(value = "books", key = "#id"),
        @CacheEvict(value = "booksByTitle", allEntries = true),
        @CacheEvict(value = "booksByAuthor", allEntries = true),
        @CacheEvict(value = "booksByCategory", allEntries = true)
    })
    @Transactional
    public void deleteBook(Long id) {
        getBookById(id);
        repository.deleteById(id);
    }

    @CacheEvict(value = {"books", "booksByTitle", "booksByAuthor", "booksByCategory"}, allEntries = true)
    public void clearAllCaches() { /* Cleared by annotation */ }
}
