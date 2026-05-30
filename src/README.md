/**
* Main class demonstrating the Library Management System.
* Shows usage of:
* 1. OOP Concepts: Inheritance, Encapsulation, Polymorphism, Abstraction
* 2. SOLID Principles: Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion
* 3. Design Patterns: Observer Pattern, Strategy Pattern, Singleton Pattern
* 4. Collections: List, Set, Map
* 5. Logging Framework: Custom Logger utility
**/

# Complete Implementation Summary

## ✅ ALL TECHNICAL REQUIREMENTS IMPLEMENTED

### 1. OOP CONCEPTS ✓
- **Inheritance**: Entity abstract base class extended by Book and Patron
- **Encapsulation**: All fields private with public getters/setters
- **Polymorphism**: Observer and Strategy pattern implementations
- **Abstraction**: Abstract Entity class and multiple interfaces

### 2. SOLID PRINCIPLES ✓
- **Single Responsibility**: Each class has ONE primary concern
    - BookService: Book inventory management only
    - PatronService: Patron operations only
    - Logger: Logging only

- **Open/Closed**: Add new strategies without modifying existing code
    - New FineStrategy implementations extend system
    - New Observer implementations extend notification system

- **Liskov Substitution**: Subtypes substitute for base types
    - LinearFineStrategy & ProgressiveFineStrategy swap seamlessly
    - Different factories swap seamlessly

- **Interface Segregation**: Focused, segregated interfaces
    - IBookService: Book operations only
    - IPatronService: Patron operations only
    - Observer: Notification only
    - FineStrategy: Fine calculation only

- **Dependency Inversion**: Depend on abstractions
    - Services depend on interfaces, not concrete implementations
    - Constructor injection for factories

### 3. DESIGN PATTERNS (2+) ✓

**Pattern #1: Factory Pattern**
- BookFactory interface + StandardBookFactory
- PatronFactory interface + StandardPatronFactory
- Encapsulates object creation logic
- Location: utility/ package

**Pattern #2: Observer Pattern**
- Observable class extends PatronService
- Observer interface + LibraryEventListener
- Event-driven notifications
- Events: PATRON_ADDED, BOOK_BORROWED, OVERDUE_BOOKS, etc.

**Pattern #3: Strategy Pattern**
- FineStrategy interface
- LinearFineStrategy ($0.50/day)
- ProgressiveFineStrategy (tiered pricing)
- Used in BorrowRecord for flexible fine calculations

**Bonus Pattern #4: Singleton Pattern**
- Logger ensures single instance across application

### 4. JAVA COLLECTIONS ✓

**List<T>**: Ordered collections
- books: ArrayList<Book>
- patrons: ArrayList<Patron>
- borrowHistory: ArrayList<BorrowRecord>

**Set<T>**: Unique items (prevent duplicates)
- currentlyBorrowedISBNs: HashSet<String>
- Prevents patron from borrowing same book twice

**Map<K, V>**: Fast key-based lookups
- isbnIndex: HashMap<String, Book>
- patronIdIndex: HashMap<String, Patron>
- emailIndex: HashMap<String, Patron>
- Performance: O(1) instead of O(n) for lookups

### 5. LOGGING FRAMEWORK ✓

**Logger Utility** (Singleton Pattern)
- Centralized logging across entire application
- File output: library_management.log
- Console output with timestamps
- Three levels: INFO, WARNING, ERROR

**Logged Events**:
- Book operations (add, remove, checkout, return)
- Patron operations (add, update, activate, deactivate)
- Observer notifications
- Strategy selections
- Errors and warnings

---

## FILES CREATED

### Entity Classes (Inheritance)
- entity/Entity.java - Abstract base class
- entity/Book.java - Extends Entity
- entity/Patron.java - Extends Entity (with Set usage)
- entity/BorrowRecord.java - With Strategy pattern

### Service Interfaces (Interface Segregation)
- service/IBookService.java
- service/IPatronService.java

### Service Implementations (SOLID principles)
- service/BookService.java - HashMap for O(1) lookups
- service/PatronService.java - Extends Observable (Observer pattern)

### Utility Classes (Design Patterns)
- utility/Logger.java - Singleton pattern
- utility/Observer.java - Observer pattern interface
- utility/Observable.java - Observable implementation
- utility/FineStrategy.java - Strategy pattern interface
- utility/LinearFineStrategy.java - Strategy implementation
- utility/ProgressiveFineStrategy.java - Strategy implementation
- utility/BookFactory.java - Factory pattern interface
- utility/StandardBookFactory.java - Factory implementation
- utility/PatronFactory.java - Factory pattern interface
- utility/StandardPatronFactory.java - Factory implementation

### Main & Listeners
- Main.java - Demonstrates all patterns
- LibraryEventListener.java - Observer implementation

### Documentation
- TECHNICAL_IMPLEMENTATION.md - Comprehensive guide

---

## KEY IMPROVEMENTS

### Performance
- HashMap indexes: O(1) lookups instead of O(n)
- Massive improvement for large inventories

### Extensibility
- Add new fine strategies without modifying existing code
- Add new event listeners without modifying existing code
- Add new factories without modifying existing code

### Maintainability
- Clear separation of concerns (SOLID)
- Well-organized file structure
- Comprehensive logging for debugging

### Reliability
- Thread-safe Logger (Singleton)
- Null checks and error handling
- Event-driven architecture for real-time updates

### Testability
- Dependency injection allows easy mocking
- Interfaces allow creating test doubles
- Logging can be verified for testing

---

## DEMONSTRATION (Main.java)

The Main class demonstrates:
1. ✓ Factory Pattern: Books and patrons created via factories
2. ✓ Observer Pattern: Event listener receives notifications
3. ✓ Strategy Pattern: Different fine calculation strategies
4. ✓ Collections: List, Set, Map all in use
5. ✓ Logging: All operations logged to file and console
6. ✓ OOP: Inheritance, encapsulation, polymorphism
7. ✓ SOLID: All principles applied

---

## USAGE

```java
// Initialize with dependency injection
BookService bookService = new BookService();
PatronService patronService = new PatronService();

// Attach observer (Observer pattern)
LibraryEventListener listener = new LibraryEventListener();
patronService.attach(listener);

// Create books (Factory pattern)
bookService.addBook("1984", "Orwell", "ISBN-001", 1949, 3);

// Create patrons (Factory pattern)
patronService.addPatron("P001", "John", "Doe", "john@library.com", "555");

// Borrow books (triggers events via Observer pattern)
patronService.borrowBook("P001", "ISBN-001", bookService);

// Calculate fines (Strategy pattern)
FineStrategy strategy = new LinearFineStrategy();
double fine = strategy.calculateFine(5);  // 5 days overdue

// All logged to file and console (Logging framework)
// Fast lookups via HashMap (Collections - Map)
```

---

## DESIGN PATTERNS CHECKLIST

- ✅ **Factory Pattern**: Book & Patron factories
- ✅ **Observer Pattern**: Event notification system
- ✅ **Strategy Pattern**: Fine calculation strategies
- ✅ **Singleton Pattern**: Logger instance
- ✅ **Collections**: List, Set, Map usage
- ✅ **Inheritance**: Entity base class
- ✅ **Interfaces**: Segregated contracts
- ✅ **SOLID**: All five principles
- ✅ **Logging**: Comprehensive framework
- ✅ **DI/IoC**: Constructor injection

---

## WHAT'S NEXT?

To extend the system:

1. **Add new fine strategy**:
   ```java
   public class FixedPenaltyFineStrategy implements FineStrategy {
       public double calculateFine(long daysOverdue) { ... }
   }
   ```

2. **Add new event listener**:
   ```java
   public class EmailNotifier implements Observer {
       public void update(String event) { ... }
   }
   ```

3. **Add new factory**:
   ```java
   public class PremiumBookFactory implements BookFactory { ... }
   ```

All without modifying existing code! This is the power of SOLID + Design Patterns.

---

## COMPILATION

```bash
cd D:\Intellij\LibraryManagementSystem
javac -d . src/*.java src/entity/*.java src/service/*.java src/utility/*.java
java -cp . Main
```

All files are organized and ready to compile!

