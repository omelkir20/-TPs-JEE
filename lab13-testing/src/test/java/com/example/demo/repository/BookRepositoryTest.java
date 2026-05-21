package com.example.demo.repository;

import com.example.demo.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    @Test
    public void whenFindByAuthor_thenReturnBooks() {
        Book book1 = new Book("Spring Boot Testing", "John Doe", "1234567890", 29.99);
        Book book2 = new Book("Advanced Spring Boot", "John Doe", "0987654321", 39.99);
        Book book3 = new Book("Java Fundamentals", "Jane Smith", "5432167890", 19.99);
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.flush();

        List<Book> foundBooks = bookRepository.findByAuthor("John Doe");

        assertThat(foundBooks).hasSize(2);
        assertThat(foundBooks).extracting(Book::getTitle)
                              .containsExactlyInAnyOrder("Spring Boot Testing", "Advanced Spring Boot");
    }

    @Test
    public void whenFindByIsbn_thenReturnBook() {
        Book savedBook = new Book("Spring Boot Testing", "John Doe", "1234567890", 29.99);
        entityManager.persist(savedBook);
        entityManager.flush();

        Book foundBook = bookRepository.findByIsbn("1234567890");

        assertThat(foundBook).isNotNull();
        assertThat(foundBook.getTitle()).isEqualTo("Spring Boot Testing");
    }

    @Test
    public void whenFindByPriceBetween_thenReturnBooksInRange() {
        entityManager.persist(new Book("Cheap Book", "Author A", "111", 9.99));
        entityManager.persist(new Book("Mid Book", "Author B", "222", 29.99));
        entityManager.persist(new Book("Expensive Book", "Author C", "333", 99.99));
        entityManager.flush();

        List<Book> books = bookRepository.findByPriceBetween(10.0, 50.0);
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Mid Book");
    }

    @Test
    public void whenFindByRating_thenReturnBooksWithRating() {
        Book b1 = new Book("High Rated", "Author A", "444", 20.0);
        b1.setRating(5);
        Book b2 = new Book("Low Rated", "Author B", "555", 15.0);
        b2.setRating(2);
        entityManager.persist(b1);
        entityManager.persist(b2);
        entityManager.flush();

        List<Book> books = bookRepository.findByRating(5);
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("High Rated");
    }
}
