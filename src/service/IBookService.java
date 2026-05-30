package service;

import entity.Book;
import java.util.List;
import java.util.Set;

/**
 * Interface for Book service operations.
 * Implements Interface Segregation principle (ISP).
 * Clients depend on this abstraction, not the concrete implementation.
 */
public interface IBookService {
    // Add operations
    void addBook(String title, String author, String ISBN, int publicationYear, int copies);

    // Remove operations
    boolean removeBook(String ISBN);
    boolean removeOneCopy(String ISBN);

    // Checkout/Return operations
    boolean checkoutBook(String ISBN);
    boolean returnBook(String ISBN);

    // Search operations
    Book searchByISBN(String ISBN);
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);

    // Query operations
    List<Book> getAllBooks();
    List<Book> getAvailableBooks();
    List<Book> getBorrowedBooks();
    int getTotalBooks();

    // Display operations
    void displayAllBooks();
}

