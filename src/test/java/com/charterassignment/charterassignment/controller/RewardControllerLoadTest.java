package com.charterassignment.charterassignment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RewardControllerLoadTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void test1000ConcurrentUsers() throws InterruptedException {
        int totalRequests = 1000;
        // Use a thread pool of 100 to simulate high concurrency 
        // while avoiding overwhelming the local machine's network ports instantly.
        ExecutorService executorService = Executors.newFixedThreadPool(100); 
        CountDownLatch latch = new CountDownLatch(totalRequests);
        AtomicInteger successCount = new AtomicInteger();
        AtomicInteger errorCount = new AtomicInteger();

        for (int i = 0; i < totalRequests; i++) {
            executorService.execute(() -> {
                try {
                    ResponseEntity<String> response = restTemplate.getForEntity("/api/v1/customers/rewards", String.class);
                    if (response.getStatusCode() == HttpStatus.OK) {
                        successCount.incrementAndGet();
                    } else {
                        errorCount.incrementAndGet();
                    }
                } catch (Exception e) {
                    errorCount.incrementAndGet();
                } finally {
                    latch.countDown();
                }
            });
        }

        // Wait up to 30 seconds for all 1000 requests to complete
        latch.await(30, TimeUnit.SECONDS);
        executorService.shutdown();

        assertEquals(1000, successCount.get(), "All 1000 requests should return 200 OK");
        assertEquals(0, errorCount.get(), "There should be zero errors");
    }
}
