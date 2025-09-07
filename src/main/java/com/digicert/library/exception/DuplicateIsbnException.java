package com.digicert.library.exception;

/**
 * Exception thrown when attempting to create or update a book with a duplicate ISBN
 */
public class DuplicateIsbnException extends RuntimeException {
    
    public DuplicateIsbnException(String message) {
        super(message);
    }
    
    public DuplicateIsbnException(String message, Throwable cause) {
        super(message, cause);
    }
}
