package com.example.demo;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        bookRepository.deleteAll();
        bookRepository.save(new Book("Spring Boot Testing", "John Doe", "1234567890", 29.99));
        bookRepository.save(new Book("Advanced Spring Boot", "John Doe", "0987654321", 39.99));
    }

    @Test
    public void testGetAllBooks() throws Exception {
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testCreateAndRetrieveBook() throws Exception {
        Book newBook = new Book("New Integration Book", "Int Author", "5555555555", 24.99);

        String responseJson = mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newBook)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("New Integration Book")))
                .andReturn().getResponse().getContentAsString();

        Book created = objectMapper.readValue(responseJson, Book.class);

        mockMvc.perform(get("/api/books/" + created.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isbn", is("5555555555")));
    }

    @Test
    public void testDeleteBook() throws Exception {
        Book b = bookRepository.save(new Book("To Delete", "Author X", "9999999999", 9.99));

        mockMvc.perform(delete("/api/books/" + b.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/books/" + b.getId()))
                .andExpect(status().isNotFound());
    }
}
