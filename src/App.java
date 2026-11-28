public class App {

    public static void main(String[] args) {

        // 1. Create library
        Library library = new Library();

        // 2. Create users
        Reader reader = new Reader("R001", "Tom");
        Employee employee = new Employee("E001", "Jack");

        library.addUser(reader);
        library.addUser(employee);

        // 3. Create physical book
        PhysicalBook book = new PhysicalBook(
            "ISBN001", "Java Programming", "James"
        );

        PhysicalCopy copy1 = new PhysicalCopy("C001");
        PhysicalCopy copy2 = new PhysicalCopy("C002");

        book.addCopy(copy1);
        book.addCopy(copy2);

        library.addBook(book);

        // 4. Create ebook
        EBook ebook = new EBook(
            "ISBN002", "Object Oriented Programming", "John"
        );

        EBookLicense license = new EBookLicense("L001");

        ebook.addLicense(license);
        library.addBook(ebook);

        // 5. Display books
        System.out.println("=== Book List ===");

        for (Book b : library.getBooks()) {
            System.out.println(
                b.getTitle() + " | Available: "
                + b.getAvailableCount()
            );
        }

        // 6. Search books
        System.out.println("\n=== Search Books ===");

        for (Book b : library.searchBooks("Java")) {
            System.out.println(b.getTitle());
        }

        // 7. Borrow books
        System.out.println("\n=== Borrow Books ===");

        System.out.println(library.borrowBook(reader, copy1));
        System.out.println(library.borrowBook(reader, license));

        System.out.println("Active loans: "
            + reader.getActiveLoans());

        System.out.println("Available physical copies: "
            + book.getAvailableCount());

        System.out.println("Available ebook licenses: "
            + ebook.getAvailableCount());

        // 8. Test duplicate borrowing
        System.out.println("\n=== Duplicate Borrowing ===");

        System.out.println(library.borrowBook(reader, copy1));

        // 9. Display loan records
        System.out.println("\n=== Loan Records ===");

        for (Loan loan : library.getLoans()) {
            System.out.println("Reader: "
                + loan.getReader().getName());

            System.out.println("Borrow date: "
                + loan.getBorrowDate());

            System.out.println("Due date: "
                + loan.getDueDate());

            System.out.println("Fine: "
                + library.calculateFine(loan));

            System.out.println("----------------");
        }

        // 10. Return books
        System.out.println("\n=== Return Books ===");

        System.out.println(library.returnBook(reader, copy1));
        System.out.println(library.returnBook(reader, license));

        System.out.println("Active loans: "
            + reader.getActiveLoans());

        System.out.println("Available physical copies: "
            + book.getAvailableCount());

        System.out.println("Available ebook licenses: "
            + ebook.getAvailableCount());
    }
}