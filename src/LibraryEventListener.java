import utility.Observer;
import utility.Logger;

public class LibraryEventListener implements Observer {
    private Logger logger = Logger.getInstance();

    @Override
    public void update(String event) {
        System.out.println("[EVENT NOTIFICATION] " + event);
        logger.info("Event received: " + event);
    }
}

