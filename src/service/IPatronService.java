package service;

import entity.Patron;
import java.util.List;

/**
 * Interface for Patron service operations.
 * Implements Interface Segregation principle (ISP).
 * Clients depend on this abstraction, not the concrete implementation.
 */
public interface IPatronService {
    // Add/Remove operations
    void addPatron(String patronId, String firstName, String lastName, String email, String phoneNumber);
    boolean removePatron(String patronId);

    // Update operations
    boolean updatePatron(String patronId, String firstName, String lastName, String email, String phoneNumber);
    boolean deactivatePatron(String patronId);
    boolean activatePatron(String patronId);

    // Borrow/Return operations
    boolean borrowBook(String patronId, String ISBN, IBookService bookService);
    boolean returnBook(String patronId, String ISBN, IBookService bookService);

    // Search operations
    Patron findPatronById(String patronId);
    List<Patron> findPatronsByName(String name);

    // Display operations
    void displayPatronBorrowingHistory(String patronId);
    void displayOverdueBooks(String patronId);
    void displayAllPatrons();
    void clearPatrons();
}

