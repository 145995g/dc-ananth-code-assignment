package com.digicert.library.service;

import com.digicert.library.dto.BookDto;
import com.digicert.library.exception.BookNotFoundException;
import com.digicert.library.exception.DuplicateIsbnException;
import com.digicert.library.model.Book;
import com.digicert.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for Book operations
 * 
 * This service layer contains the business logic for book management
 * and acts as an intermediary between the controller and repository layers.
 */
@Service
@Transactional
public class BookService {
    
    private final BookRepository bookRepository;
    
    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    /**
     * Get all books in the library
     * 
     * @return list of all books
     */
    @Transactional(readOnly = true)
    public List<BookDto> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get a book by its ID
     * 
     * @param id the book ID
     * @return the book DTO
     * @throws BookNotFoundException if book is not found
     */
    @Transactional(readOnly = true)
    public BookDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        return convertToDto(book);
    }
    
    /**
     * Get a book by its ISBN
     * 
     * @param isbn the book ISBN
     * @return the book DTO
     * @throws BookNotFoundException if book is not found
     */
    @Transactional(readOnly = true)
    public BookDto getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ISBN: " + isbn));
        return convertToDto(book);
    }
    
    /**
     * Create a new book
     * 
     * @param bookDto the book data
     * @return the created book DTO
     * @throws DuplicateIsbnException if ISBN already exists
     */
    public BookDto createBook(BookDto bookDto) {
        // Check if ISBN already exists
        if (bookRepository.existsByIsbn(bookDto.getIsbn())) {
            throw new DuplicateIsbnException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }
        
        Book book = convertToEntity(bookDto);
        book.setIsAvailable(true); // New books are available by default
        Book savedBook = bookRepository.save(book);
        return convertToDto(savedBook);
    }
    
    /**
     * Update an existing book
     * 
     * @param id the book ID
     * @param bookDto the updated book data
     * @return the updated book DTO
     * @throws BookNotFoundException if book is not found
     * @throws DuplicateIsbnException if ISBN already exists for another book
     */
    public BookDto updateBook(Long id, BookDto bookDto) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        
        // Check if ISBN is being changed and if it already exists for another book
        if (!existingBook.getIsbn().equals(bookDto.getIsbn()) && 
            bookRepository.existsByIsbn(bookDto.getIsbn())) {
            throw new DuplicateIsbnException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }
        
        // Update the existing book with new data
        updateBookFromDto(existingBook, bookDto);
        Book updatedBook = bookRepository.save(existingBook);
        return convertToDto(updatedBook);
    }
    
    /**
     * Delete a book by its ID
     * 
     * @param id the book ID
     * @throws BookNotFoundException if book is not found
     */
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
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
    @Transactional(readOnly = true)
    public List<BookDto> searchBooks(String title, String author, String genre, Boolean isAvailable) {
        return bookRepository.searchBooks(title, author, genre, isAvailable)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get available books
     * 
     * @return list of available books
     */
    @Transactional(readOnly = true)
    public List<BookDto> getAvailableBooks() {
        return bookRepository.findByIsAvailableTrue()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get books by author
     * 
     * @param author the author name
     * @return list of books by the specified author
     */
    @Transactional(readOnly = true)
    public List<BookDto> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorIgnoreCase(author)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get books by genre
     * 
     * @param genre the genre
     * @return list of books in the specified genre
     */
    @Transactional(readOnly = true)
    public List<BookDto> getBooksByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get library statistics
     * 
     * @return statistics about the library
     */
    @Transactional(readOnly = true)
    public LibraryStats getLibraryStats() {
        long totalBooks = bookRepository.count();
        long availableBooks = bookRepository.countByIsAvailable(true);
        long unavailableBooks = bookRepository.countByIsAvailable(false);
        
        return new LibraryStats(totalBooks, availableBooks, unavailableBooks);
    }
    
    /**
     * Convert Book entity to BookDto
     */
    private BookDto convertToDto(Book book) {
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setDescription(book.getDescription());
        dto.setPublicationYear(book.getPublicationYear());
        dto.setGenre(book.getGenre());
        dto.setPageCount(book.getPageCount());
        dto.setIsAvailable(book.getIsAvailable());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());
        return dto;
    }
    
    /**
     * Convert BookDto to Book entity
     */
    private Book convertToEntity(BookDto dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setDescription(dto.getDescription());
        book.setPublicationYear(dto.getPublicationYear());
        book.setGenre(dto.getGenre());
        book.setPageCount(dto.getPageCount());
        book.setIsAvailable(dto.getIsAvailable());
        return book;
    }
    
    /**
     * Update existing Book entity with data from BookDto
     */
    private void updateBookFromDto(Book book, BookDto dto) {
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setDescription(dto.getDescription());
        book.setPublicationYear(dto.getPublicationYear());
        book.setGenre(dto.getGenre());
        book.setPageCount(dto.getPageCount());
        book.setIsAvailable(dto.getIsAvailable());
    }
    
    /**
     * Inner class for library statistics
     */
    public static class LibraryStats {
        private final long totalBooks;
        private final long availableBooks;
        private final long unavailableBooks;
        
        public LibraryStats(long totalBooks, long availableBooks, long unavailableBooks) {
            this.totalBooks = totalBooks;
            this.availableBooks = availableBooks;
            this.unavailableBooks = unavailableBooks;
        }
        
        public long getTotalBooks() { return totalBooks; }
        public long getAvailableBooks() { return availableBooks; }
        public long getUnavailableBooks() { return unavailableBooks; }
    }
}
