package com.digicert.library.controller;

import com.digicert.library.dto.BookDto;
import com.digicert.library.exception.BookNotFoundException;
import com.digicert.library.exception.DuplicateIsbnException;
import com.digicert.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Book operations
 * 
 * This controller provides RESTful endpoints for managing books in the library.
 * It includes comprehensive CRUD operations and search functionality.
 */
@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "API for managing library books")
@CrossOrigin(origins = "*")
public class BookController {
    
    private final BookService bookService;
    
    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    
    /**
     * Get all books in the library
     * 
     * @return list of all books
     */
    @GetMapping
    @Operation(summary = "Get all books", description = "Retrieve a list of all books in the library")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all books")
    public ResponseEntity<List<BookDto>> getAllBooks() {
        List<BookDto> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get a book by its ID
     * 
     * @param id the book ID
     * @return the book details
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID", description = "Retrieve a specific book by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Book found"),
        @ApiResponse(responseCode = "404", description = "Book not found")
    })
    public ResponseEntity<BookDto> getBookById(
            @Parameter(description = "Book ID") @PathVariable Long id) {
        try {
            BookDto book = bookService.getBookById(id);
            return ResponseEntity.ok(book);
        } catch (BookNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get a book by its ISBN
     * 
     * @param isbn the book ISBN
     * @return the book details
     */
    @GetMapping("/isbn/{isbn}")
    @Operation(summary = "Get book by ISBN", description = "Retrieve a specific book by its ISBN")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Book found"),
        @ApiResponse(responseCode = "404", description = "Book not found")
    })
    public ResponseEntity<BookDto> getBookByIsbn(
            @Parameter(description = "Book ISBN") @PathVariable String isbn) {
        try {
            BookDto book = bookService.getBookByIsbn(isbn);
            return ResponseEntity.ok(book);
        } catch (BookNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Create a new book
     * 
     * @param bookDto the book data
     * @return the created book
     */
    @PostMapping
    @Operation(summary = "Create a new book", description = "Add a new book to the library")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Book created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid book data"),
        @ApiResponse(responseCode = "409", description = "Book with ISBN already exists")
    })
    public ResponseEntity<BookDto> createBook(
            @Parameter(description = "Book data") @Valid @RequestBody BookDto bookDto) {
        try {
            BookDto createdBook = bookService.createBook(bookDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
        } catch (DuplicateIsbnException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
    
    /**
     * Update an existing book
     * 
     * @param id the book ID
     * @param bookDto the updated book data
     * @return the updated book
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update a book", description = "Update an existing book's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Book updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid book data"),
        @ApiResponse(responseCode = "404", description = "Book not found"),
        @ApiResponse(responseCode = "409", description = "Book with ISBN already exists")
    })
    public ResponseEntity<BookDto> updateBook(
            @Parameter(description = "Book ID") @PathVariable Long id,
            @Parameter(description = "Updated book data") @Valid @RequestBody BookDto bookDto) {
        try {
            BookDto updatedBook = bookService.updateBook(id, bookDto);
            return ResponseEntity.ok(updatedBook);
        } catch (BookNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (DuplicateIsbnException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
    
    /**
     * Delete a book
     * 
     * @param id the book ID
     * @return no content response
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book", description = "Remove a book from the library")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Book deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Book not found")
    })
    public ResponseEntity<Void> deleteBook(
            @Parameter(description = "Book ID") @PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return ResponseEntity.noContent().build();
        } catch (BookNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Search books by various criteria
     * 
     * @param title title search term (optional)
     * @param author author search term (optional)
     * @param genre genre search term (optional)
     * @param isAvailable availability status (optional)
     * @return list of books matching the search criteria
     */
    @GetMapping("/search")
    @Operation(summary = "Search books", description = "Search books by title, author, genre, or availability")
    @ApiResponse(responseCode = "200", description = "Search completed successfully")
    public ResponseEntity<List<BookDto>> searchBooks(
            @Parameter(description = "Title search term") @RequestParam(required = false) String title,
            @Parameter(description = "Author search term") @RequestParam(required = false) String author,
            @Parameter(description = "Genre search term") @RequestParam(required = false) String genre,
            @Parameter(description = "Availability status") @RequestParam(required = false) Boolean isAvailable) {
        
        List<BookDto> books = bookService.searchBooks(title, author, genre, isAvailable);
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get available books
     * 
     * @return list of available books
     */
    @GetMapping("/available")
    @Operation(summary = "Get available books", description = "Retrieve all books that are currently available")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved available books")
    public ResponseEntity<List<BookDto>> getAvailableBooks() {
        List<BookDto> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get books by author
     * 
     * @param author the author name
     * @return list of books by the specified author
     */
    @GetMapping("/author/{author}")
    @Operation(summary = "Get books by author", description = "Retrieve all books by a specific author")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved books by author")
    public ResponseEntity<List<BookDto>> getBooksByAuthor(
            @Parameter(description = "Author name") @PathVariable String author) {
        List<BookDto> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get books by genre
     * 
     * @param genre the genre
     * @return list of books in the specified genre
     */
    @GetMapping("/genre/{genre}")
    @Operation(summary = "Get books by genre", description = "Retrieve all books in a specific genre")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved books by genre")
    public ResponseEntity<List<BookDto>> getBooksByGenre(
            @Parameter(description = "Genre") @PathVariable String genre) {
        List<BookDto> books = bookService.getBooksByGenre(genre);
        return ResponseEntity.ok(books);
    }
    
    /**
     * Get library statistics
     * 
     * @return library statistics
     */
    @GetMapping("/stats")
    @Operation(summary = "Get library statistics", description = "Retrieve statistics about the library")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved library statistics")
    public ResponseEntity<Map<String, Object>> getLibraryStats() {
        BookService.LibraryStats stats = bookService.getLibraryStats();
        Map<String, Object> response = Map.of(
            "totalBooks", stats.getTotalBooks(),
            "availableBooks", stats.getAvailableBooks(),
            "unavailableBooks", stats.getUnavailableBooks()
        );
        return ResponseEntity.ok(response);
    }
}
