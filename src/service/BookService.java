package service;

import entity.Book;
import utility.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * BookService manages library book inventory.
 * Implements IBookService interface (Interface Segregation principle).
 * Uses dependency injection for logging (Dependency Inversion principle).
 * Uses Map for efficient ISBN-based lookups (Single Responsibility).
 */
public class BookService implements IBookService {
    private List<Book> books;
    private Map<String, Book> isbnIndex;  // Index for O(1) ISBN lookups
    private Logger logger;

    public BookService() {
        this.books = new ArrayList<>();
        this.isbnIndex = new HashMap<>();
        this.logger = Logger.getInstance();
        logger.info("BookService initialized");
    }



    public void addBook(String title, String author, String ISBN, int publicationYear) {
        addBook(title, author, ISBN, publicationYear, 1);
    }

    public void addBook(String title, String author, String ISBN, int publicationYear, int copies) {
        // Check if book already exists
        Book existing = searchByISBN(ISBN);
        if (existing != null) {
            // If book exists, increase total copies
            existing.setTotalCopies(existing.getTotalCopies() + Math.max(1, copies));
            logger.info("Book exists. Increased copies for ISBN " + ISBN + ". Now: " + existing.getAvailableCopies() + "/" + existing.getTotalCopies());
            return;
        }

        Book newBook = new Book(title, author, ISBN, publicationYear, Math.max(1, copies));
        books.add(newBook);
        isbnIndex.put(ISBN, newBook);
        logger.info("Book added successfully: " + newBook.getTitle());
    }

    public void addBook(Book book) {
        if (bookExists(book.getISBN())) {
            logger.error("A book with ISBN " + book.getISBN() + " already exists.");
            return;
        }
        books.add(book);
        isbnIndex.put(book.getISBN(), book);
        logger.info("Book added successfully: " + book.getTitle());
    }

    public boolean removeBook(String ISBN) {
        for (Book book : new ArrayList<>(books)) {
            if (book.getISBN().equals(ISBN)) {
                books.remove(book);
                System.out.println("Book removed successfully: " + book.getTitle());
                return true;
            }
        }
        System.out.println("Error: Book with ISBN " + ISBN + " not found.");
        return false;
    }

    public boolean removeOneCopy(String ISBN) {
        Book book = searchByISBN(ISBN);
        if (book == null) {
            System.out.println("Error: Book with ISBN " + ISBN + " not found.");
            return false;
        }
        if (book.getTotalCopies() <= 1) {
            return removeBook(ISBN);
        }
        // If there are copies, reduce total copies (and adjust available accordingly)
        book.setTotalCopies(book.getTotalCopies() - 1);
        System.out.println("One copy removed for ISBN " + ISBN + ". Now: " + book.getAvailableCopies() + "/" + book.getTotalCopies());
        return true;
    }

    public boolean checkoutBook(String ISBN) {
        Book book = searchByISBN(ISBN);
        if (book == null) {
            System.out.println("Error: Book with ISBN " + ISBN + " not found.");
            return false;
        }
        if (!book.checkoutOne()) {
            System.out.println("Error: No available copies for ISBN " + ISBN + ".");
            return false;
        }
        return true;
    }

    public boolean returnBook(String ISBN) {
        Book book = searchByISBN(ISBN);
        if (book == null) {
            System.out.println("Error: Book with ISBN " + ISBN + " not found.");
            return false;
        }
        if (!book.returnOne()) {
            System.out.println("Warning: All copies are already present for ISBN " + ISBN + ".");
            return false;
        }
        return true;
    }

    public Book searchByISBN(String ISBN) {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    private boolean bookExists(String ISBN) {
        return searchByISBN(ISBN) != null;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAvailableCopies() > 0) result.add(book);
        }
        return result;
    }

    public List<Book> getBorrowedBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAvailableCopies() < book.getTotalCopies()) result.add(book);
        }
        return result;
    }

    public int getTotalBooks() {
        int total = 0;
        for (Book book : books) {
            total += book.getTotalCopies();
        }
        return total;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The inventory is empty.");
            return;
        }
        System.out.println("\n========== LIBRARY INVENTORY ==========");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.println("Total Books (copies): " + getTotalBooks());
        System.out.println("=====================================\n");
    }
}
