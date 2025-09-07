package com.digicert.library.repository;

import com.digicert.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Book entity
 * 
 * This interface extends JpaRepository to provide CRUD operations
 * and custom query methods for the Book entity.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    /**
     * Find a book by its ISBN
     * 
     * @param isbn the ISBN to search for
     * @return Optional containing the book if found
     */
    Optional<Book> findByIsbn(String isbn);
    
    /**
     * Find books by author name (case-insensitive)
     * 
     * @param author the author name to search for
     * @return list of books by the specified author
     */
    List<Book> findByAuthorIgnoreCase(String author);
    
    /**
     * Find books by title containing the given text (case-insensitive)
     * 
     * @param title the title text to search for
     * @return list of books with titles containing the specified text
     */
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    /**
     * Find books by genre (case-insensitive)
     * 
     * @param genre the genre to search for
     * @return list of books in the specified genre
     */
    List<Book> findByGenreIgnoreCase(String genre);
    
    /**
     * Find books by publication year
     * 
     * @param year the publication year to search for
     * @return list of books published in the specified year
     */
    List<Book> findByPublicationYear(Integer year);
    
    /**
     * Find available books
     * 
     * @return list of books that are currently available
     */
    List<Book> findByIsAvailableTrue();
    
    /**
     * Find unavailable books
     * 
     * @return list of books that are currently unavailable
     */
    List<Book> findByIsAvailableFalse();
    
    /**
     * Search books by multiple criteria
     * 
     * @param title title search term (optional)
     * @param author author search term (optional)
     * @param genre genre search term (optional)
     * @param isAvailable availability status (optional)
     * @return list of books matching the search criteria
     */
    @Query("SELECT b FROM Book b WHERE " +
           "(:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:author IS NULL OR LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))) AND " +
           "(:genre IS NULL OR LOWER(b.genre) LIKE LOWER(CONCAT('%', :genre, '%'))) AND " +
           "(:isAvailable IS NULL OR b.isAvailable = :isAvailable)")
    List<Book> searchBooks(@Param("title") String title, 
                          @Param("author") String author, 
                          @Param("genre") String genre, 
                          @Param("isAvailable") Boolean isAvailable);
    
    /**
     * Check if a book with the given ISBN exists
     * 
     * @param isbn the ISBN to check
     * @return true if a book with the ISBN exists, false otherwise
     */
    boolean existsByIsbn(String isbn);
    
    /**
     * Count books by availability status
     * 
     * @param isAvailable the availability status
     * @return count of books with the specified availability status
     */
    long countByIsAvailable(Boolean isAvailable);
}

