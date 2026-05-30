package service;

import entity.Book;
import entity.Patron;
import utility.Logger;
import utility.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * PatronService manages library patron (member) operations.
 * Implements IPatronService interface (Interface Segregation principle).
 * Uses dependency injection for logging (Dependency Inversion principle).
 * Extends Observable for Observer pattern (notification system).
 * Uses Map for efficient patron ID lookups.
 */
public class PatronService extends Observable implements IPatronService {
    private List<Patron> patrons;
    private Map<String, Patron> patronIdIndex;  // Index for O(1) patron ID lookups
    private Map<String, Patron> emailIndex;     // Index for O(1) email lookups
    private Logger logger;

    public PatronService() {
        this.patrons = new ArrayList<>();
        this.patronIdIndex = new HashMap<>();
        this.emailIndex = new HashMap<>();
        this.logger = Logger.getInstance();
        logger.info("PatronService initialized");
    }


    public void addPatron(String patronId, String firstName, String lastName, String email, String phoneNumber) {
        if (patronExists(patronId)) {
            logger.warning("A patron with ID " + patronId + " already exists.");
            return;
        }

        Patron newPatron = new Patron(patronId, firstName, lastName, email, phoneNumber);
        patrons.add(newPatron);
        patronIdIndex.put(patronId, newPatron);
        emailIndex.put(email, newPatron);
        logger.info("Patron added successfully: " + newPatron.getFullName());
        notifyObservers("PATRON_ADDED: " + newPatron.getFullName());
    }

    public void addPatron(Patron patron) {
        if (patronExists(patron.getPatronId())) {
            logger.warning("A patron with ID " + patron.getPatronId() + " already exists.");
            return;
        }
        patrons.add(patron);
        patronIdIndex.put(patron.getPatronId(), patron);
        emailIndex.put(patron.getEmail(), patron);
        logger.info("Patron added successfully: " + patron.getFullName());
        notifyObservers("PATRON_ADDED: " + patron.getFullName());
    }

    public boolean updatePatron(String patronId, String firstName, String lastName, String email, String phoneNumber) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        // Update email index if email changed
        String oldEmail = patron.getEmail();
        if (!oldEmail.equals(email)) {
            emailIndex.remove(oldEmail);
            emailIndex.put(email, patron);
        }

        patron.setFirstName(firstName);
        patron.setLastName(lastName);
        patron.setEmail(email);
        patron.setPhoneNumber(phoneNumber);
        logger.info("Patron updated successfully: " + patron.getFullName());
        notifyObservers("PATRON_UPDATED: " + patron.getFullName());
        return true;
    }

    public boolean removePatron(String patronId) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        patrons.remove(patron);
        patronIdIndex.remove(patronId);
        emailIndex.remove(patron.getEmail());
        logger.info("Patron removed successfully: " + patron.getFullName());
        notifyObservers("PATRON_REMOVED: " + patron.getFullName());
        return true;
    }

    public boolean deactivatePatron(String patronId) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        patron.setActive(false);
        logger.info("Patron deactivated: " + patron.getFullName());
        notifyObservers("PATRON_DEACTIVATED: " + patron.getFullName());
        return true;
    }

    public boolean activatePatron(String patronId) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        patron.setActive(true);
        logger.info("Patron activated: " + patron.getFullName());
        notifyObservers("PATRON_ACTIVATED: " + patron.getFullName());
        return true;
    }

    public boolean borrowBook(String patronId, String ISBN, IBookService bookService) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        if (!patron.isActive()) {
            logger.warning("Patron account is inactive: " + patron.getFullName());
            return false;
        }

        // Check if patron already has this book
        if (patron.hasCurrentlyBorrowedBook(ISBN)) {
            logger.warning("Patron " + patron.getFullName() + " already has this book borrowed.");
            return false;
        }

        Book book = bookService.searchByISBN(ISBN);
        if (book == null) {
            logger.warning("Book with ISBN " + ISBN + " not found in inventory.");
            return false;
        }

        // Try to checkout from inventory
        if (!bookService.checkoutBook(ISBN)) {
            return false;
        }

        // Record borrow in patron history
        patron.borrowBook(book);
        logger.info(patron.getFullName() + " borrowed: " + book.getTitle());
        notifyObservers("BOOK_BORROWED: " + patron.getFullName() + " borrowed " + book.getTitle());
        return true;
    }

    /**
     * Record a book return transaction. Uses IBookService to update inventory.
     */
    public boolean returnBook(String patronId, String ISBN, IBookService bookService) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return false;
        }

        if (patron.returnBook(ISBN)) {
            // update inventory
            if (!bookService.returnBook(ISBN)) {
                logger.warning("Inventory not updated for ISBN " + ISBN + ".");
            }
            logger.info(patron.getFullName() + " returned book with ISBN: " + ISBN);
            notifyObservers("BOOK_RETURNED: " + patron.getFullName() + " returned ISBN " + ISBN);
            return true;
        } else {
            logger.warning("Patron did not borrow this book or it was already returned.");
            return false;
        }
    }

    public Patron findPatronById(String patronId) {
        return patronIdIndex.get(patronId);  // O(1) lookup using HashMap
    }

    public List<Patron> findPatronsByName(String name) {
        List<Patron> results = new ArrayList<>();
        String lowerName = name.toLowerCase();
        for (Patron patron : patrons) {
            if (patron.getFullName().toLowerCase().contains(lowerName) ||
                patron.getFirstName().toLowerCase().contains(lowerName) ||
                patron.getLastName().toLowerCase().contains(lowerName)) {
                results.add(patron);
            }
        }
        return results;
    }

    public Patron findPatronByEmail(String email) {
        return emailIndex.get(email);  // O(1) lookup using HashMap
    }


    public void displayPatronBorrowingHistory(String patronId) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return;
        }

        System.out.println("\n========== BORROWING HISTORY ==========");
        System.out.println(patron.getDetailedInfo());
        System.out.println("\nBorrowings:");

        if (patron.getBorrowHistory().isEmpty()) {
            System.out.println("  No borrowing history.");
        } else {
            for (int i = 0; i < patron.getBorrowHistory().size(); i++) {
                System.out.println("\n" + (i + 1) + ". ");
                System.out.print(patron.getBorrowHistory().get(i).getFormattedRecord());
            }
        }
        System.out.println("========================================\n");
        logger.info("Displayed borrowing history for patron: " + patron.getFullName());
    }

    private boolean patronExists(String patronId) {
        return findPatronById(patronId) != null;
    }

    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patrons);
    }

    public List<Patron> getActivePatrons() {
        List<Patron> active = new ArrayList<>();
        for (Patron patron : patrons) {
            if (patron.isActive()) {
                active.add(patron);
            }
        }
        return active;
    }

    public int getTotalPatrons() {
        return patrons.size();
    }

    public void displayOverdueBooks(String patronId) {
        Patron patron = findPatronById(patronId);
        if (patron == null) {
            logger.warning("Patron with ID " + patronId + " not found.");
            return;
        }

        List<String> overdueBooks = new ArrayList<>();
        for (var record : patron.getBorrowHistory()) {
            if (record.isOverdue()) {
                overdueBooks.add(record.getBook().getTitle() +
                               " (" + record.getDaysOverdue() + " days overdue, Fine: $" +
                               String.format("%.2f", record.calculateFine()) + ")");
            }
        }

        if (overdueBooks.isEmpty()) {
            logger.info(patron.getFullName() + " has no overdue books.");
            System.out.println(patron.getFullName() + " has no overdue books.");
        } else {
            System.out.println("\n========== OVERDUE BOOKS ==========");
            System.out.println("Patron: " + patron.getFullName());
            for (int i = 0; i < overdueBooks.size(); i++) {
                System.out.println((i + 1) + ". " + overdueBooks.get(i));
            }
            System.out.println("==================================\n");
            logger.warning("Patron " + patron.getFullName() + " has " + overdueBooks.size() + " overdue books");
            notifyObservers("OVERDUE_BOOKS: " + patron.getFullName() + " has " + overdueBooks.size() + " overdue books");
        }
    }

    public void displayAllPatrons() {
        if (patrons.isEmpty()) {
            logger.info("No patrons registered.");
            return;
        }
        System.out.println("\n========== REGISTERED PATRONS ==========");
        for (int i = 0; i < patrons.size(); i++) {
            System.out.println((i + 1) + ". " + patrons.get(i));
        }
        System.out.println("Total Patrons: " + patrons.size());
        System.out.println("========================================\n");
        logger.info("Displayed all " + patrons.size() + " patrons");
    }

    public void clearPatrons() {
        patrons.clear();
        patronIdIndex.clear();
        emailIndex.clear();
        logger.info("All patrons cleared.");
    }
}

