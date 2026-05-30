package utility;


public class ProgressiveFineStrategy implements FineStrategy {
    private static final double TIER1_RATE = 0.25;  // Days 1-3
    private static final double TIER2_RATE = 0.50;  // Days 4-7
    private static final double TIER3_RATE = 1.00;  // Days 8+

    @Override
    public double calculateFine(long daysOverdue) {
        Logger.getInstance().info("Calculating progressive fine for " + daysOverdue + " days overdue");

        double fine = 0.0;

        if (daysOverdue <= 3) {
            fine = daysOverdue * TIER1_RATE;
        } else if (daysOverdue <= 7) {
            fine = (3 * TIER1_RATE) + ((daysOverdue - 3) * TIER2_RATE);
        } else {
            fine = (3 * TIER1_RATE) + (4 * TIER2_RATE) + ((daysOverdue - 7) * TIER3_RATE);
        }

        return fine;
    }
}

