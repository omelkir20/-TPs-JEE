package com.example.demo.service;

import com.example.demo.exception.BookNotFoundException;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) { this.repository = repository; }

    public List<Book> getAllBooks() { return repository.findAll(); }

    public Optional<Book> getBookById(Long id) { return repository.findById(id); }

    public Book createBook(Book book) { return repository.save(book); }

    public Book updateBook(Long id, Book details) {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
        book.setTitle(details.getTitle());
        book.setAuthor(details.getAuthor());
        book.setIsbn(details.getIsbn());
        book.setPrice(details.getPrice());
        book.setDescription(details.getDescription());
        return repository.save(book);
    }

    public boolean deleteBook(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Book> getBooksByAuthor(String author) { return repository.findByAuthor(author); }

    public Book getBookByIsbn(String isbn) { return repository.findByIsbn(isbn); }

    public List<Book> getBooksByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    public List<Book> getBooksByRating(Integer rating) { return repository.findByRating(rating); }
}
