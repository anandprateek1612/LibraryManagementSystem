package entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class Patron extends Entity {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private List<BorrowRecord> borrowHistory;
    private Set<String> currentlyBorrowedISBNs;  // Track borrowed ISBNs to prevent duplicates
    private boolean isActive;

    // Constructor
    public Patron(String patronId, String firstName, String lastName, String email, String phoneNumber) {
        super(patronId);  // Use patronId as unique identifier for Entity base class
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowHistory = new ArrayList<>();
        this.currentlyBorrowedISBNs = new HashSet<>();
        this.isActive = true;
    }

    public String getPatronId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


    public LocalDate getRegistrationDate() {
        return createdDate;
    }

    public List<BorrowRecord> getBorrowHistory() {
        return new ArrayList<>(borrowHistory);
    }

    public boolean isActive() {
        return isActive;
    }

    public int getTotalBooksCheckedOut() {
        return (int) borrowHistory.stream()
                .filter(record -> record.getReturnDate() == null)
                .count();
    }

    public int getTotalBooksBorrowed() {
        return borrowHistory.size();
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void borrowBook(Book book) {
        BorrowRecord record = new BorrowRecord(book, LocalDate.now());
        borrowHistory.add(record);
        currentlyBorrowedISBNs.add(book.getISBN());
    }

    public boolean returnBook(String ISBN) {
        for (BorrowRecord record : borrowHistory) {
            if (record.getBook().getISBN().equals(ISBN) && record.getReturnDate() == null) {
                record.setReturnDate(LocalDate.now());
                currentlyBorrowedISBNs.remove(ISBN);
                return true;
            }
        }
        return false;
    }

    /**
     * Check if patron has already borrowed a specific book (by ISBN)
     */
    public boolean hasCurrentlyBorrowedBook(String ISBN) {
        return currentlyBorrowedISBNs.contains(ISBN);
    }

    /**
     * Calculate total outstanding fines
     */
    public double getTotalOutstandingFines() {
        double totalFine = 0.0;
        for (BorrowRecord record : borrowHistory) {
            totalFine += record.calculateFine();
        }
        return totalFine;
    }

    @Override
    public String getDisplayName() {
        return getFullName();
    }

    public List<Book> getCurrentlyBorrowedBooks() {
        List<Book> borrowed = new ArrayList<>();
        for (BorrowRecord record : borrowHistory) {
            if (record.getReturnDate() == null) {
                borrowed.add(record.getBook());
            }
        }
        return borrowed;
    }

    @Override
    public String toString() {
        return "Patron{" +
                "patronId='" + id + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", registrationDate=" + createdDate +
                ", currentlyBorrowed=" + getTotalBooksCheckedOut() +
                ", totalBorrowed=" + getTotalBooksBorrowed() +
                ", isActive=" + isActive +
                '}';
    }

    public String getDetailedInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PATRON DETAILS ===\n");
        sb.append("Patron ID: ").append(id).append("\n");
        sb.append("Name: ").append(getFullName()).append("\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Phone: ").append(phoneNumber).append("\n");
        sb.append("Registration Date: ").append(createdDate).append("\n");
        sb.append("Status: ").append(isActive ? "Active" : "Inactive").append("\n");
        sb.append("Books Currently Borrowed: ").append(getTotalBooksCheckedOut()).append("\n");
        sb.append("Total Books Borrowed: ").append(getTotalBooksBorrowed()).append("\n");
        sb.append("Outstanding Fines: $").append(String.format("%.2f", getTotalOutstandingFines())).append("\n");
        return sb.toString();
    }
}

