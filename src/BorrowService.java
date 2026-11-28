import java.util.ArrayList;

public class BorrowService {

    private ArrayList<Loan> loans = new ArrayList<>();
    private FineCalculator fineCalculator = new FineCalculator();

    public boolean borrow(Reader reader, Borrowable item) {

        if (!reader.canBorrow()) {
            return false;
        }

        if (!item.isAvailable()) {
            return false;
        }

        if (!item.borrow()) {
            return false;
        }

        reader.addLoan();

        Loan loan = new Loan(reader, item);
        loans.add(loan);

        return true;
    }

    public boolean returnBook(Reader reader, Borrowable item) {

        for (Loan loan : loans) {

            if (loan.getReader() == reader
                && loan.getItem() == item
                && !loan.isReturned()) {

                if (!item.returnItem()) {
                    return false;
                }

                loan.markReturned();
                reader.removeLoan();

                return true;
            }
        }

        return false;
    }

    public ArrayList<Loan> getLoans() {
        return new ArrayList<>(loans);
    }

    public ArrayList<Loan> getReaderLoans(Reader reader) {

        ArrayList<Loan> result = new ArrayList<>();

        for (Loan loan : loans) {
            if (loan.getReader() == reader) {
                result.add(loan);
            }
        }

        return result;
    }

    public int calculateFine(Loan loan) {
        return fineCalculator.calculateFine(loan);
    }
}