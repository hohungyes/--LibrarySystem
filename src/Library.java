import java.util.ArrayList;

public class Library {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Book> books = new ArrayList<>();
    private BorrowService borrowService = new BorrowService();

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public ArrayList<User> getUsers() {
        return new ArrayList<>(users);
    }

    public ArrayList<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public User findUser(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }

        return null;
    }

    public Book findBook(String isbn) {
        for (Book book : books) {
            if (book.getISBN().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    public ArrayList<Book> searchBooks(String keyword) {
        ArrayList<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    public boolean borrowBook(Reader reader, Borrowable item) {
        return borrowService.borrow(reader, item);
    }

    public boolean returnBook(Reader reader, Borrowable item) {
        return borrowService.returnBook(reader, item);
    }

    public ArrayList<Loan> getLoans() {
        return borrowService.getLoans();
    }

    public ArrayList<Loan> getReaderLoans(Reader reader) {
        return borrowService.getReaderLoans(reader);
    }

    public int calculateFine(Loan loan) {
        return borrowService.calculateFine(loan);
    }
}