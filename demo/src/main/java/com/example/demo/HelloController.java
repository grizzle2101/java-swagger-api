package com.example.demo;

import java.util.Map;

// Correct Spring Imports
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // CRITICAL: Use Spring's version
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Your Model Imports
import com.example.demo.models.AccountRequest;
import models.Account;

// Swagger Documentation Imports
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Account Management", description = "Endpoints for handling bank accounts")
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(@RequestParam(defaultValue = "World") String name) {
        return String.format("Hello, %s!", name);
    }

    @GetMapping("/accounts/{id}")
    public Account getAccount(@PathVariable String id) {
        return new Account(id, "John Doe", "IBAN-123", "sort-123", "123 fake street", 123.123);
    }

    /**
     * POST /accounts
     * This method now uses the correct Spring @RequestBody annotation.
     */
    @PostMapping("/accounts")
    @Operation(summary = "Submit account details")
    public ResponseEntity<Map<String, String>> createAccount(@RequestBody AccountRequest account) {
        
        // This will now print the actual data instead of null!
        System.out.println("Processing account: " + account);

        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "Account " + account.accountNumber() + " received"
        ));
    }
}