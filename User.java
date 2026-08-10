public class User {
    private String username;
    private String password;
    private int driverLicense;
    private boolean type; // true = customer, false = rental agent

    public User(String username, String password, int driverLicense, boolean type) {
        // TODO: Initialize fields
    }

    public String getUsername() { return null; }
    public int getDriverLicense() { return 0; }
    public boolean getType() { return false; }

    public boolean checkPassword(String pass) {
        // TODO: Implement password check logic
        return false;
    }

    public boolean canAddCar() {
        // TODO: Implement permission check
        return false;
    }

    @Override
    public String toString() {
        return "User";
    }
}
