package com.digicert.library.service;

import com.digicert.library.dto.BookDto;
import com.digicert.library.dto.BookPartialUpdateDto;
import com.digicert.library.exception.BookNotFoundException;
import com.digicert.library.exception.DuplicateIsbnException;
import com.digicert.library.model.Book;
import com.digicert.library.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Book operations
 * 
 * This service layer contains the business logic for book management
 * and acts as an intermediary between the controller and repository layers.
 */
@Service
public class BookService {
    
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);
    private final BookRepository bookRepository;
    
    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    /**
     * Partially update an existing book by applying non-null fields
     *
     * @param id the book ID
     * @param partialUpdate the fields to update (only non-null are applied)
     * @return the updated book DTO
     * @throws BookNotFoundException if book is not found
     * @throws DuplicateIsbnException if new ISBN conflicts with another book
     */
    @Transactional
    public BookDto partialUpdateBook(Long id, BookPartialUpdateDto partialUpdate) {
        logger.debug("BookService.partialUpdateBook() - Partially updating book ID: {}", id);

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("BookService.partialUpdateBook() - Book not found with ID: {}", id);
                    return new BookNotFoundException("Book not found with id: " + id);
                });

        // ISBN conflict check only if provided and different
        if (partialUpdate.getIsbn() != null && !partialUpdate.getIsbn().equals(existingBook.getIsbn())) {
            if (bookRepository.existsByIsbn(partialUpdate.getIsbn())) {
                logger.warn("BookService.partialUpdateBook() - Duplicate ISBN found: {}", partialUpdate.getIsbn());
                throw new DuplicateIsbnException("Book with ISBN " + partialUpdate.getIsbn() + " already exists");
            }
            existingBook.setIsbn(partialUpdate.getIsbn());
        }

        if (partialUpdate.getTitle() != null) {
            existingBook.setTitle(partialUpdate.getTitle());
        }
        if (partialUpdate.getAuthor() != null) {
            existingBook.setAuthor(partialUpdate.getAuthor());
        }
        if (partialUpdate.getDescription() != null) {
            existingBook.setDescription(partialUpdate.getDescription());
        }
        if (partialUpdate.getPublicationYear() != null) {
            existingBook.setPublicationYear(partialUpdate.getPublicationYear());
        }
        if (partialUpdate.getGenre() != null) {
            existingBook.setGenre(partialUpdate.getGenre());
        }
        if (partialUpdate.getPageCount() != null) {
            existingBook.setPageCount(partialUpdate.getPageCount());
        }
        if (partialUpdate.getIsAvailable() != null) {
            existingBook.setIsAvailable(partialUpdate.getIsAvailable());
        }

        Book updatedBook = bookRepository.save(existingBook);
        logger.info("BookService.partialUpdateBook() - Successfully partially updated book ID: {}", id);
        return convertToDto(updatedBook);
    }

    /**
     * Get all books in the library
     * 
     * @return list of all books
     */
    public List<BookDto> getAllBooks() {
        logger.debug("BookService.getAllBooks() - Retrieving all books from repository");
        List<Book> books = bookRepository.findAll();
        logger.debug("BookService.getAllBooks() - Found {} books in repository", books.size());
        return books.stream()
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
    public BookDto getBookById(Long id) {
        logger.debug("BookService.getBookById() - Looking for book with ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("BookService.getBookById() - Book not found with ID: {}", id);
                    return new BookNotFoundException("Book not found with id: " + id);
                });
        logger.debug("BookService.getBookById() - Found book: {} by {}", book.getTitle(), book.getAuthor());
        return convertToDto(book);
    }
    
    
    /**
     * Create a new book
     * 
     * @param bookDto the book data
     * @return the created book DTO
     * @throws DuplicateIsbnException if ISBN already exists
     */
    @Transactional
    public BookDto createBook(BookDto bookDto) {
        logger.debug("BookService.createBook() - Creating book: {} with ISBN: {}", 
                    bookDto.getTitle(), bookDto.getIsbn());
        
        // Check if ISBN already exists
        if (bookRepository.existsByIsbn(bookDto.getIsbn())) {
            logger.warn("BookService.createBook() - Duplicate ISBN found: {}", bookDto.getIsbn());
            throw new DuplicateIsbnException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }
        
        Book book = convertToEntity(bookDto);
        book.setIsAvailable(true); // New books are available by default
        Book savedBook = bookRepository.save(book);
        logger.info("BookService.createBook() - Successfully created book with ID: {} and title: {}", 
                   savedBook.getId(), savedBook.getTitle());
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
    @Transactional
    public BookDto updateBook(Long id, BookDto bookDto) {
        logger.debug("BookService.updateBook() - Updating book ID: {} with title: {}", 
                    id, bookDto.getTitle());
        
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("BookService.updateBook() - Book not found with ID: {}", id);
                    return new BookNotFoundException("Book not found with id: " + id);
                });
        
        // Check if ISBN is being changed and if it already exists for another book
        if (!existingBook.getIsbn().equals(bookDto.getIsbn()) && 
            bookRepository.existsByIsbn(bookDto.getIsbn())) {
            logger.warn("BookService.updateBook() - Duplicate ISBN found: {}", bookDto.getIsbn());
            throw new DuplicateIsbnException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }
        
        // Update the existing book with new data
        updateBookFromDto(existingBook, bookDto);
        Book updatedBook = bookRepository.save(existingBook);
        logger.info("BookService.updateBook() - Successfully updated book ID: {} with title: {}", 
                   id, updatedBook.getTitle());
        return convertToDto(updatedBook);
    }
    
    /**
     * Delete a book by its ID
     * 
     * @param id the book ID
     * @throws BookNotFoundException if book is not found
     */
    @Transactional
    public void deleteBook(Long id) {
        logger.debug("BookService.deleteBook() - Deleting book with ID: {}", id);
        
        if (!bookRepository.existsById(id)) {
            logger.warn("BookService.deleteBook() - Book not found with ID: {}", id);
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        
        bookRepository.deleteById(id);
        logger.info("BookService.deleteBook() - Successfully deleted book with ID: {}", id);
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
    
}
