package entity;

public class Book extends Entity {
    private String title;
    private String author;
    private String ISBN;
    private int publicationYear;
    private int totalCopies;
    private int availableCopies;

    // Default constructor with single copy
    public Book(String title, String author, String ISBN, int publicationYear) {
        this(title, author, ISBN, publicationYear, 1);
    }

    // Constructor with copies
    public Book(String title, String author, String ISBN, int publicationYear, int copies) {
        super(ISBN);  // Use ISBN as unique identifier for Entity base class
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.publicationYear = publicationYear;
        this.totalCopies = Math.max(1, copies);
        this.availableCopies = this.totalCopies;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < 1) return;
        int borrowed = this.totalCopies - this.availableCopies;
        this.totalCopies = totalCopies;
        // Ensure availableCopies remains consistent (cannot be negative)
        this.availableCopies = Math.max(0, this.totalCopies - borrowed);
    }

    // Methods to checkout and return copies
    public boolean checkoutOne() {
        if (availableCopies <= 0) return false;
        availableCopies--;
        return true;
    }

    public boolean returnOne() {
        if (availableCopies >= totalCopies) return false;
        availableCopies++;
        return true;
    }

    @Override
    public String getDisplayName() {
        return title + " by " + author;
    }

    // toString method
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", ISBN='" + ISBN + '\'' +
                ", publicationYear=" + publicationYear +
                ", available=" + availableCopies + "/" + totalCopies +
                '}';
    }
}
