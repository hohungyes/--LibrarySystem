import java.util.ArrayList;

public class EBook extends Book {

    private ArrayList<EBookLicense> licenses;

    public EBook(String isbn, String title, String author) {
        super(isbn, title, author);
        licenses = new ArrayList<>();
    }

    public void addLicense(EBookLicense license) {
        licenses.add(license);
    }

    public ArrayList<EBookLicense> getLicenses() {
        return new ArrayList<>(licenses);
    }

    public int getTotalCount() {
        return licenses.size();
    }

    @Override
    public int getAvailableCount() {
        int count = 0;

        for (EBookLicense license : licenses) {
            if (license.isAvailable()) {
                count++;
            }
        }

        return count;
    }
}