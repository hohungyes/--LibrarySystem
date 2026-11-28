import java.util.ArrayList;

public class PhysicalBook extends Book {

    private ArrayList<PhysicalCopy> copies;

    public PhysicalBook(String isbn, String title, String author) {
        super(isbn, title, author);
        copies = new ArrayList<>();
    }

    public void addCopy(PhysicalCopy copy) {
        copies.add(copy);
    }

    public ArrayList<PhysicalCopy> getCopies() {
        return new ArrayList<>(copies);
    }

    public int getTotalCount() {
        return copies.size();
    }

    @Override
    public int getAvailableCount() {
        int count = 0;

        for (PhysicalCopy copy : copies) {
            if (copy.isAvailable()) {
                count++;
            }
        }

        return count;
    }
}
