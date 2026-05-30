package utility;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.util.logging.Level;

/**
 * Logger utility using Java's built-in logging framework.
 * Implements Singleton pattern for centralized logging.
 */
public class Logger {
    private static Logger instance;
    private java.util.logging.Logger logger;
    private static final String LOG_FILE = "library_management.log";

    private Logger() {
        logger = java.util.logging.Logger.getLogger("LibraryManagementSystem");
        logger.setLevel(Level.ALL);

        try {
            FileHandler fileHandler = new FileHandler(LOG_FILE, true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            System.err.println("Failed to initialize file logger: " + e.getMessage());
        }
    }

    /**
     * Get singleton instance of Logger
     */
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    /**
     * Log info level message
     */
    public void info(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String formattedMessage = "[" + timestamp + "] " + message;
        logger.info(formattedMessage);
        System.out.println("[INFO] " + formattedMessage);
    }

    /**
     * Log warning level message
     */
    public void warning(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String formattedMessage = "[" + timestamp + "] " + message;
        logger.warning(formattedMessage);
        System.out.println("[WARNING] " + formattedMessage);
    }

    /**
     * Log error level message
     */
    public void error(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String formattedMessage = "[" + timestamp + "] " + message;
        logger.severe(formattedMessage);
        System.err.println("[ERROR] " + formattedMessage);
    }

    /**
     * Log severe error with exception
     */
    public void error(String message, Exception e) {
        error(message + " - " + e.getMessage());
    }
}

