package com.digicert.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the DigiCert Library API
 * 
 * This Spring Boot application provides RESTful endpoints for managing
 * a digital library with CRUD operations for books.
 */
@SpringBootApplication
public class LibraryApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApiApplication.class, args);
    }
}

