public class Employee extends User {

    public Employee(String userId, String name) {
        super(userId, name);
    }

    public boolean canManageBooks() {
        return true;
    }
}
