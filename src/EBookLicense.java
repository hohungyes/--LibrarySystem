public class EBookLicense implements Borrowable {

    private String licenseId;
    private boolean available = true;

    public EBookLicense(String licenseId) {
        this.licenseId = licenseId;
    }

    public String getLicenseId() {
        return licenseId;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public int getLoanPeriod() {
        return 14;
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