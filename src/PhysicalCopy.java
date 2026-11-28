public class PhysicalCopy implements Borrowable {

    private String copyId;
    private boolean available = true;

    public PhysicalCopy(String copyId) {
        this.copyId = copyId;
    }

    public String getCopyId() {
        return copyId;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public int getLoanPeriod() {
        return 21;
    }

    @Override
    public boolean borrow() {
        if (!available) {
            return false;
        }

        available = false;
        return true;
    }

    @Override
    public boolean returnItem() {
        if (available) {
            return false;
        }

        available = true;
        return true;
    }
}