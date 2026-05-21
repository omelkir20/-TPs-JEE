package com.example.apigateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/books")
    public Mono<Map<String, String>> bookFallback() {
        return Mono.just(Map.of("status", "error",
                "message", "Book Service is currently unavailable. Please try again later."));
    }

    @GetMapping("/users")
    public Mono<Map<String, String>> userFallback() {
        return Mono.just(Map.of("status", "error",
                "message", "User Service is currently unavailable. Please try again later."));
    }

    @GetMapping("/analytics")
    public Mono<Map<String, String>> analyticsFallback() {
        return Mono.just(Map.of("status", "error",
                "message", "Analytics Service is currently unavailable. Please try again later."));
    }
}
