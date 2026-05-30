import service.BookService;
import service.PatronService;
import utility.*;


public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.info("========================================");
        logger.info("    Library Management System Start");
        logger.info("========================================");

        // Initialize services
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();

        // Attach observer to PatronService (Observer pattern)
        LibraryEventListener eventListener = new LibraryEventListener();
        patronService.attach(eventListener);
        logger.info("Event listener attached to patron service (Observer Pattern)");

        System.out.println("\n=== Adding Books ===");
        bookService.addBook("The Great Gatsby", "F. Scott Fitzgerald", "ISBN-001", 1925, 3);
        bookService.addBook("To Kill a Mockingbird", "Harper Lee", "ISBN-002", 1960, 2);
        bookService.addBook("1984", "George Orwell", "ISBN-003", 1949, 4);
        bookService.addBook("Pride and Prejudice", "Jane Austen", "ISBN-004", 1813, 2);
        bookService.addBook("The Catcher in the Rye", "J.D. Salinger", "ISBN-005", 1951, 1);

        System.out.println("\n=== Adding Patrons ===");
        patronService.addPatron("P001", "Alice", "Johnson", "alice@library.com", "555-0001");
        patronService.addPatron("P002", "Bob", "Smith", "bob@library.com", "555-0002");
        patronService.addPatron("P003", "Carol", "White", "carol@library.com", "555-0003");

        System.out.println("\n=== Displaying Inventory ===");
        bookService.displayAllBooks();

        System.out.println("\n=== Borrowing Books ===");
        patronService.borrowBook("P001", "ISBN-001", bookService);
        patronService.borrowBook("P001", "ISBN-002", bookService);
        patronService.borrowBook("P002", "ISBN-003", bookService);
        patronService.borrowBook("P003", "ISBN-004", bookService);

        System.out.println("\n=== Displaying Patron Borrowing History ===");
        patronService.displayPatronBorrowingHistory("P001");

        System.out.println("\n=== Searching Books ===");
        System.out.println("Searching for books by author 'George Orwell':");
        bookService.searchByAuthor("George Orwell").forEach(book -> System.out.println("  - " + book.getTitle()));

        System.out.println("\n=== Updating Patron Information ===");
        patronService.updatePatron("P002", "Robert", "Smith", "robert.smith@library.com", "555-0022");

        System.out.println("\n=== Returning Books ===");
        patronService.returnBook("P001", "ISBN-001", bookService);
        patronService.returnBook("P002", "ISBN-003", bookService);

        System.out.println("\n=== Displaying All Patrons ===");
        patronService.displayAllPatrons();

        System.out.println("\n=== Testing Strategy Pattern (Fine Calculation) ===");
        testFineCalculationStrategies();

        System.out.println("\n=== Testing Fine Calculation on Overdue Books ===");
        testOverdueBooksAndFines(patronService);

        System.out.println("\n=== Inventory Status ===");
        bookService.displayAllBooks();

        logger.info("========================================");
        logger.info("    Library Management System End");
        logger.info("========================================");
    }

    private static void testFineCalculationStrategies() {
        System.out.println("Linear Strategy: $0.50 per day");
        FineStrategy linearStrategy = new LinearFineStrategy();
        System.out.println("  5 days overdue: $" + String.format("%.2f", linearStrategy.calculateFine(5)));
        System.out.println("  10 days overdue: $" + String.format("%.2f", linearStrategy.calculateFine(10)));

        System.out.println("\nProgressive Strategy: $0.25 (days 1-3), $0.50 (days 4-7), $1.00 (days 8+)");
        FineStrategy progressiveStrategy = new ProgressiveFineStrategy();
        System.out.println("  2 days overdue: $" + String.format("%.2f", progressiveStrategy.calculateFine(2)));
        System.out.println("  5 days overdue: $" + String.format("%.2f", progressiveStrategy.calculateFine(5)));
        System.out.println("  10 days overdue: $" + String.format("%.2f", progressiveStrategy.calculateFine(10)));
    }

    private static void testOverdueBooksAndFines(PatronService patronService) {
        patronService.displayOverdueBooks("P001");
    }
}