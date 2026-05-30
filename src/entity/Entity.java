package entity;

import java.time.LocalDate;

/**
 * Abstract base class for library entities (Book, Patron, etc.)
 * Implements encapsulation and provides common functionality.
 * Demonstrates abstraction principle.
 */
public abstract class Entity {
    protected String id;
    protected LocalDate createdDate;

    public Entity(String id) {
        this.id = id;
        this.createdDate = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Abstract method - must be implemented by subclasses
     */
    public abstract String getDisplayName();

    @Override
    public abstract String toString();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Entity entity = (Entity) obj;
        return id.equals(entity.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

