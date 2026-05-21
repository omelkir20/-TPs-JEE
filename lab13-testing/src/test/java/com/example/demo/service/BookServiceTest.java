package com.example.demo.service;

import com.example.demo.exception.BookNotFoundException;
import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book1;
    private Book book2;

    @BeforeEach
    public void setup() {
        book1 = new Book(1L, "Spring Boot Testing", "John Doe", "1234567890", 29.99);
        book2 = new Book(2L, "Advanced Spring Boot", "John Doe", "0987654321", 39.99);
    }

    @Test
    public void whenGetAllBooks_thenReturnBookList() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> books = bookService.getAllBooks();

        assertThat(books).hasSize(2);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    public void whenGetBookById_thenReturnBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Optional<Book> found = bookService.getBookById(1L);

        assertThat(found).isPresent();
        assertThat(found.get()).isEqualTo(book1);
    }

    @Test
    public void whenCreateBook_thenReturnSavedBook() {
        Book toSave = new Book("New Book", "New Author", "1111111111", 19.99);
        when(bookRepository.save(any(Book.class))).thenReturn(new Book(3L, "New Book", "New Author", "1111111111", 19.99));

        Book saved = bookService.createBook(toSave);

        assertThat(saved.getId()).isEqualTo(3L);
        verify(bookRepository, times(1)).save(toSave);
    }

    @Test
    public void whenUpdateBook_thenReturnUpdated() {
        Book updates = new Book("Updated", "Updated Author", "1234567890", 49.99);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(bookRepository.save(any(Book.class))).thenAnswer(i -> i.getArgument(0));

        Book updated = bookService.updateBook(1L, updates);

        assertThat(updated.getTitle()).isEqualTo("Updated");
        assertThat(updated.getPrice()).isEqualTo(49.99);
    }

    @Test
    public void whenUpdateNonExistentBook_thenThrowException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.updateBook(99L, book1))
                .isInstanceOf(BookNotFoundException.class);
    }

    @Test
    public void whenDeleteExistingBook_thenReturnTrue() {
        when(bookRepository.existsById(1L)).thenReturn(true);
        doNothing().when(bookRepository).deleteById(1L);

        boolean result = bookService.deleteBook(1L);

        assertThat(result).isTrue();
        verify(bookRepository).deleteById(1L);
    }

    @Test
    public void whenDeleteNonExistentBook_thenReturnFalse() {
        when(bookRepository.existsById(99L)).thenReturn(false);

        boolean result = bookService.deleteBook(99L);

        assertThat(result).isFalse();
        verify(bookRepository, never()).deleteById(any());
    }
}
