package com.example.analytics.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class AnalyticsService {
    private static final Logger logger = LoggerFactory.getLogger(AnalyticsService.class);

    private final AtomicInteger bookCreatedCount = new AtomicInteger(0);
    private final AtomicInteger bookUpdatedCount = new AtomicInteger(0);
    private final AtomicInteger bookDeletedCount = new AtomicInteger(0);
    private final AtomicInteger userRegisteredCount = new AtomicInteger(0);

    public void recordBookCreated(Object book) {
        bookCreatedCount.incrementAndGet();
        logger.info("Book created event recorded. Total: {}", bookCreatedCount.get());
    }

    public void recordBookUpdated(Object book) {
        bookUpdatedCount.incrementAndGet();
        logger.info("Book updated event recorded. Total: {}", bookUpdatedCount.get());
    }

    public void recordBookDeleted(Object book) {
        bookDeletedCount.incrementAndGet();
        logger.info("Book deleted event recorded. Total: {}", bookDeletedCount.get());
    }

    public void recordUserRegistered(Object user) {
        userRegisteredCount.incrementAndGet();
        logger.info("User registered event recorded. Total: {}", userRegisteredCount.get());
    }

    public Map<String, Integer> getStats() {
        Map<String, Integer> stats = new ConcurrentHashMap<>();
        stats.put("booksCreated", bookCreatedCount.get());
        stats.put("booksUpdated", bookUpdatedCount.get());
        stats.put("booksDeleted", bookDeletedCount.get());
        stats.put("usersRegistered", userRegisteredCount.get());
        return stats;
    }
}
