public class FineCalculator {

    private static final int FINE_PER_DAY = 5;

    public int calculateFine(Loan loan) {
        long overdueDays = loan.getOverdueDays();

        return Math.toIntExact(overdueDays * FINE_PER_DAY);
    }

    public int getFinePerDay() {
        return FINE_PER_DAY;
    }
}