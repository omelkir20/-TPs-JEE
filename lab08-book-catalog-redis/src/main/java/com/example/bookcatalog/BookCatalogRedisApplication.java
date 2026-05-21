package com.example.bookcatalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BookCatalogRedisApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookCatalogRedisApplication.class, args);
    }
}
