package com.digicert.library.controller;

import com.digicert.library.dto.BookDto;
import com.digicert.library.dto.BookPartialUpdateDto;
import com.digicert.library.service.BookService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Book operations
 * 
 * This controller provides RESTful endpoints for managing books in the library.
 * It includes comprehensive CRUD operations and search functionality.
 */
@RestController
@RequestMapping("/library-api/v1/books")
public class BookController {
    
    private static final Logger logger = LoggerFactory.getLogger(BookController.class);
    private final BookService bookService;
    
    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    
    /**
     * Partially update fields of an existing book
     *
     * @param id the book ID
     * @param partialUpdate fields to update (non-null fields are applied)
     * @return the updated book
     */
    @PatchMapping("/{id}")
    public ResponseEntity<BookDto> partialUpdateBook(@PathVariable Long id,
                                                     @Valid @RequestBody BookPartialUpdateDto partialUpdate) {
        logger.info("PATCH /api/v1/books/{} - Partially updating book", id);
        BookDto updatedBook = bookService.partialUpdateBook(id, partialUpdate);
        logger.info("PATCH /api/v1/books/{} - Successfully partially updated book", id);
        return ResponseEntity.ok(updatedBook);
    }

    /**
     * Get all books in the library
     * 
     * @return list of all books
     */
    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        logger.info("GET /api/v1/books - Retrieving all books");
        List<BookDto> books = bookService.getAllBooks();
        logger.info("GET /api/v1/books - Successfully retrieved {} books", books.size());
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get a book by its ID
     * 
     * @param id the book ID
     * @return the book details
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        logger.info("GET /api/v1/books/{} - Retrieving book by ID", id);
        BookDto book = bookService.getBookById(id);
        logger.info("GET /api/v1/books/{} - Successfully retrieved book: {}", id, book.getTitle());
        return ResponseEntity.ok(book);
    }
    
    
    /**
     * Create a new book
     * 
     * @param bookDto the book data
     * @return the created book
     */
    @PostMapping
    public ResponseEntity<BookDto> createBook(@Valid @RequestBody BookDto bookDto) {
        logger.info("POST /api/v1/books - Creating new book: {}", bookDto.getTitle());
        BookDto createdBook = bookService.createBook(bookDto);
        logger.info("POST /api/v1/books - Successfully created book with ID: {} and title: {}", 
                   createdBook.getId(), createdBook.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }
    
    /**
     * Update an existing book
     * 
     * @param id the book ID
     * @param bookDto the updated book data
     * @return the updated book
     */
    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long id, @Valid @RequestBody BookDto bookDto) {
        logger.info("PUT /api/v1/books/{} - Updating book: {}", id, bookDto.getTitle());
        BookDto updatedBook = bookService.updateBook(id, bookDto);
        logger.info("PUT /api/v1/books/{} - Successfully updated book: {}", id, updatedBook.getTitle());
        return ResponseEntity.ok(updatedBook);
    }
    
    /**
     * Delete a book
     * 
     * @param id the book ID
     * @return no content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        logger.info("DELETE /api/v1/books/{} - Deleting book", id);
        bookService.deleteBook(id);
        logger.info("DELETE /api/v1/books/{} - Successfully deleted book", id);
        return ResponseEntity.noContent().build();
    }
    
}
