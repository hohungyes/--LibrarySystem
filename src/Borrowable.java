public interface Borrowable {

    boolean isAvailable();

    int getLoanPeriod();

    boolean borrow();

    boolean returnItem();
}