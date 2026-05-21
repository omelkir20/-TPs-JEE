package com.example.bookcatalog.service;

import com.example.bookcatalog.exception.BookNotFoundException;
import com.example.bookcatalog.model.Book;
import com.example.bookcatalog.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Book> getAllBooks() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Page<Book> getBooks(Pageable pageable) { return repository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }

    public Book createBook(Book book) { return repository.save(book); }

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

    public void deleteBook(Long id) {
        getBookById(id);
        repository.deleteById(id);
    }
}
