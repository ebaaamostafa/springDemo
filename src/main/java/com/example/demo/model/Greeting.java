package com.example.demo.model;

import java.time.LocalDateTime;

public class Greeting {
    private String message;
    private LocalDateTime timestamp;

    public Greeting(String message) {
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
