package com.example.book.service;

import com.example.book.exception.BookNotFoundException;
import com.example.book.model.Book;
import com.example.book.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) { this.repository = repository; }

    public List<Book> getAllBooks() { return repository.findAll(); }

    public Optional<Book> getBookById(Long id) { return repository.findById(id); }

    public List<Book> getBooksByUserId(Integer userId) { return repository.findByUserId(userId); }

    public Book createBook(Book book) { return repository.save(book); }

    public Book updateBook(Long id, Book details) {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
        book.setTitle(details.getTitle());
        book.setAuthor(details.getAuthor());
        book.setIsbn(details.getIsbn());
        book.setPrice(details.getPrice());
        book.setUserId(details.getUserId());
        return repository.save(book);
    }

    public void deleteBook(Long id) {
        if (!repository.existsById(id)) throw new BookNotFoundException(id);
        repository.deleteById(id);
    }
}
