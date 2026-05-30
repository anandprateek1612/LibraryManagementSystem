package utility;

public class LinearFineStrategy implements FineStrategy {
    private static final double FINE_PER_DAY = 0.50;

    @Override
    public double calculateFine(long daysOverdue) {
        Logger.getInstance().info("Calculating linear fine for " + daysOverdue + " days overdue");
        return daysOverdue * FINE_PER_DAY;
    }
}

