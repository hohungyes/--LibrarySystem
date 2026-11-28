public class Reader extends User {

    private int activeLoans = 0;
    private int borrowLimit = 5;

    public Reader(String userId, String name) {
        super(userId, name);
    }

    public boolean canBorrow() {
        return activeLoans < borrowLimit;
    }

    public int getActiveLoans() {
        return activeLoans;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public void addLoan() {
        activeLoans++;
    }

    public void removeLoan() {
        if (activeLoans > 0) {
            activeLoans--;
        }
    }
}