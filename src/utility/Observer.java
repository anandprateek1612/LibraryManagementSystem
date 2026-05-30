package utility;

/**
 * Observer interface - implements Observer pattern.
 * Allows objects to subscribe to and receive notifications about library events.
 * Demonstrates abstraction and polymorphism.
 */
public interface Observer {
    void update(String event);
}

