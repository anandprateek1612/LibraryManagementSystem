import service.BookService;
import entity.Book;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====\n");

        // Create a BookService instance
        BookService bookService = new BookService();

        // — ADD BOOKS TO INVENTORY —
        System.out.println("--- Adding Books to Inventory ---");
        bookService.addBook("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", 1960);
        bookService.addBook("1984", "George Orwell", "978-0-451-52494-2", 1949);
        bookService.addBook("Pride and Prejudice", "Jane Austen", "978-0-14-143951-8", 1813);
        bookService.addBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", 1925);
        bookService.addBook("Moby Dick", "Herman Melville", "978-0-14-018844-8", 1851);

        // Display all books
        bookService.displayAllBooks();

        // — SEARCH FUNCTIONALITY —
        System.out.println("--- Searching for Books ---");
        System.out.println("Searching for books by author 'Jane Austen':");
        for (Book book : bookService.searchByAuthor("Jane Austen")) {
            System.out.println("  - " + book);
        }

        System.out.println("\nSearching for book by ISBN '978-0-451-52494-2':");
        Book foundBook = bookService.searchByISBN("978-0-451-52494-2");
        if (foundBook != null) {
            System.out.println("  - " + foundBook);
        }

        // — UPDATE BOOK —
        System.out.println("\n--- Updating a Book ---");
        bookService.updateBook("978-0-06-112008-4", "To Kill a Mockingbird (Classic Edition)",
                               "Harper Lee", 1960);
        bookService.displayAllBooks();

        // — REMOVE BOOK —
        System.out.println("--- Removing a Book ---");
        bookService.removeBook("978-0-14-018844-8");
        bookService.displayAllBooks();

        // — ADDITIONAL OPERATIONS —
        System.out.println("--- Library Statistics ---");
        System.out.println("Total books in inventory: " + bookService.getTotalBooks());

        System.out.println("\n===== END OF DEMONSTRATION =====");
    }
}