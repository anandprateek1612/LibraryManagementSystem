package utility;

import java.util.ArrayList;
import java.util.List;

public class Observable {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            Logger.getInstance().info("Observer attached: " + observer.getClass().getSimpleName());
        }
    }

    public void detach(Observer observer) {
        if (observers.remove(observer)) {
            Logger.getInstance().info("Observer detached: " + observer.getClass().getSimpleName());
        }
    }
    public void notifyObservers(String event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
    public int getObserverCount() {
        return observers.size();
    }
}

