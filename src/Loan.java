import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    private Reader reader;
    private Borrowable item;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(Reader reader, Borrowable item) {
        this.reader = reader;
        this.item = item;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(item.getLoanPeriod());
        this.returnDate = null;
    }

    public Reader getReader() {
        return reader;
    }

    public Borrowable getItem() {
        return item;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned() {
        if (!isReturned()) {
            returnDate = LocalDate.now();
        }
    }

    public long getOverdueDays() {
        LocalDate endDate;

        if (isReturned()) {
            endDate = returnDate;
        } else {
            endDate = LocalDate.now();
        }

        long days = ChronoUnit.DAYS.between(dueDate, endDate);

        return Math.max(0, days);
    }

    public boolean isOverdue() {
        return !isReturned() && getOverdueDays() > 0;
    }
}