package entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import utility.FineStrategy;
import utility.LinearFineStrategy;

public class BorrowRecord {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private double accumulatedFine;
    private FineStrategy fineStrategy;
    private static final int DUE_DAYS = 14;

    public BorrowRecord(Book book, LocalDate borrowDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.returnDate = null;
        this.accumulatedFine = 0.0;
        this.fineStrategy = new LinearFineStrategy();  // Default strategy
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LocalDate getDueDate() {
        return borrowDate.plusDays(DUE_DAYS);
    }

    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(getDueDate());
    }

    public long getDaysOverdue() {
        if (!isOverdue()) {
            return 0;
        }
        return ChronoUnit.DAYS.between(getDueDate(), LocalDate.now());
    }

    public long getDaysBorrowed() {
        LocalDate endDate = returnDate != null ? returnDate : LocalDate.now();
        return ChronoUnit.DAYS.between(borrowDate, endDate);
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Set the fine calculation strategy (Strategy pattern)
     */
    public void setFineStrategy(FineStrategy fineStrategy) {
        this.fineStrategy = fineStrategy;
    }

    /**
     * Calculate and return the current fine based on the strategy
     */
    public double calculateFine() {
        if (isOverdue()) {
            accumulatedFine = fineStrategy.calculateFine(getDaysOverdue());
        }
        return accumulatedFine;
    }

    /**
     * Get the accumulated fine
     */
    public double getAccumulatedFine() {
        return accumulatedFine;
    }

    @Override
    public String toString() {
        String status = returnDate == null ?
            (isOverdue() ? "OVERDUE" : "BORROWED") :
            "RETURNED";

        return book.getTitle() + " | Borrowed: " + borrowDate +
               " | Due: " + getDueDate() + " | Status: " + status;
    }

    public String getFormattedRecord() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book: ").append(book.getTitle()).append("\n");
        sb.append("ISBN: ").append(book.getISBN()).append("\n");
        sb.append("Borrow Date: ").append(borrowDate).append("\n");
        sb.append("Due Date: ").append(getDueDate()).append("\n");

        if (returnDate != null) {
            sb.append("Return Date: ").append(returnDate).append("\n");
            sb.append("Days Borrowed: ").append(getDaysBorrowed()).append("\n");
        } else {
            sb.append("Status: ");
            if (isOverdue()) {
                sb.append("OVERDUE (").append(getDaysOverdue()).append(" days overdue)\n");
            } else {
                sb.append("CURRENTLY BORROWED\n");
            }
        }

        return sb.toString();
    }
}

