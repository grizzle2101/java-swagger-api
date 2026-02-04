package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import models.Account;

@RestController
// @CrossOrigin(origins = "*", allowedHeaders = "*")
@CrossOrigin(origins = "http://localhost:4200") // Only allow this frontend 4200 for Angular.
public class HelloController {

    // This maps the URL "localhost:8080/hello" to this method
    @GetMapping("/hello")
    public String sayHello(@RequestParam(defaultValue = "World") String name) {
        return String.format("Hello, %s!", name);
    }

    @GetMapping("/accounts/{id}")
    public Account getAccount(@PathVariable String id) {
        // In a real app, you'd get this from a database.
        // For now, we'll just return a hardcoded object.
        return new Account(id, "John Doe", "IBAN-123", "sort-123", "123 fake street", 123.123);
    }

    @PostMapping("/accounts")
    public ResponseEntity<String> createAccount() {
        return ResponseEntity.ok("Account created successfully");
    }
}