package service;

import entity.Book;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private List<Book> books;

    public BookService() {
        this.books = new ArrayList<>();
    }

    public void addBook(String title, String author, String ISBN, int publicationYear) {
        if (bookExists(ISBN)) {
            System.out.println("Error: A book with ISBN " + ISBN + " already exists.");
            return;
        }

        Book newBook = new Book(title, author, ISBN, publicationYear);
        books.add(newBook);
        System.out.println("Book added successfully: " + newBook.getTitle());
    }

    public void addBook(Book book) {
        if (bookExists(book.getISBN())) {
            System.out.println("Error: A book with ISBN " + book.getISBN() + " already exists.");
            return;
        }
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public boolean removeBook(String ISBN) {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                books.remove(book);
                System.out.println("Book removed successfully: " + book.getTitle());
                return true;
            }
        }
        System.out.println("Error: Book with ISBN " + ISBN + " not found.");
        return false;
    }

    public boolean removeBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println("Book removed successfully: " + book.getTitle());
                return true;
            }
        }
        System.out.println("Error: Book with title " + title + " not found.");
        return false;
    }

    public boolean updateBook(String ISBN, String newTitle, String newAuthor, int newPublicationYear) {
        for (Book book : books) {
            if (book.getISBN().equals(ISBN)) {
                book.setTitle(newTitle);
                book.setAuthor(newAuthor);
                book.setPublicationYear(newPublicationYear);
                System.out.println("Book updated successfully: " + newTitle);
                return true;
            }
        }
        System.out.println("Error: Book with ISBN " + ISBN + " not found.");
        return false;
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


    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The inventory is empty.");
            return;
        }
        System.out.println("\n========== LIBRARY INVENTORY ==========");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.println("Total Books: " + books.size());
        System.out.println("=====================================\n");
    }
}
