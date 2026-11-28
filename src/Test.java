import java.time.LocalDate;
import java.lang.reflect.Field;

public class Test {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean result) {
        if (result) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) throws Exception {

        Library library = new Library();

        Reader reader = new Reader("R001", "Tom");
        Reader other = new Reader("R002", "Jack");

        library.addUser(reader);
        library.addUser(other);

        PhysicalBook book = new PhysicalBook(
            "ISBN001", "Java Programming", "James"
        );

        PhysicalCopy[] copies = new PhysicalCopy[6];

        for (int i = 0; i < 6; i++) {
            copies[i] = new PhysicalCopy("C00" + (i + 1));
            book.addCopy(copies[i]);
        }

        library.addBook(book);

        // Test 1: Borrow limit
        boolean success = true;

        for (int i = 0; i < 5; i++) {
            if (!library.borrowBook(reader, copies[i])) {
                success = false;
            }
        }

        check("Borrow five books", success);

        check("Reject sixth book",
            !library.borrowBook(reader, copies[5]));

        check("Active loans remain five",
            reader.getActiveLoans() == 5);

        check("Sixth book remains available",
            copies[5].isAvailable());

        // Test 2: Wrong reader
        check("Reject return by another reader",
            !library.returnBook(other, copies[0]));

        check("Book remains borrowed",
            !copies[0].isAvailable());

        // Test 3: Return and duplicate return
        check("Return book successfully",
            library.returnBook(reader, copies[0]));

        check("Reject duplicate return",
            !library.returnBook(reader, copies[0]));

        check("Active loans remain four",
            reader.getActiveLoans() == 4);

        // Test 4: Borrow again
        check("Borrow returned book again",
            library.borrowBook(reader, copies[0]));

        // Test 5: Search
        check("Search existing book",
            library.searchBooks("Java").size() == 1);

        check("Case insensitive search",
            library.searchBooks("JAVA").size() == 1);

        check("Search nonexistent book",
            library.searchBooks("Python").isEmpty());

        check("Find nonexistent user",
            library.findUser("R999") == null);

        check("Find nonexistent ISBN",
            library.findBook("ISBN999") == null);

        // Test 6: Loan records
        check("Correct loan record count",
            library.getLoans().size() == 6);

        check("Correct reader loan records",
            library.getReaderLoans(reader).size() == 6);

        check("Other reader has no loans",
            library.getReaderLoans(other).isEmpty());

        // Test 7: Fine calculation
        Loan loan = new Loan(reader, copies[0]);

        check("No overdue fine",
            library.calculateFine(loan) == 0);

        // Simulate an overdue loan
        Field dueDate = Loan.class.getDeclaredField("dueDate");
        dueDate.setAccessible(true);
        dueDate.set(loan, LocalDate.now().minusDays(3));

        check("Overdue days equal three",
            loan.getOverdueDays() == 3);

        check("Overdue status",
            loan.isOverdue());

        check("Overdue fine equals 15",
            library.calculateFine(loan) == 15);

        // Test 8: Returned loan
        loan.markReturned();

        check("Loan marked as returned",
            loan.isReturned());

        check("Returned loan is no longer overdue",
            !loan.isOverdue());

        check("Returned loan retains fine",
            library.calculateFine(loan) == 15);

        // Test summary
        System.out.println("\n=== Test Summary ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));

        if (failed == 0) {
            System.out.println("ALL TESTS PASSED!");
        }
    }
}