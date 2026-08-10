public class Car {
    private String company;
    private String model;
    private int year;
    private double price;
    private boolean available;
    private String category;
    private String branch;
    private String user;

    public Car(String company, String model, int year, double price, boolean available, String category, String branch, String user) {
        // TODO: Initialize fields
    }

    public String getCompany() { return null; }
    public String getModel() { return null; }
    public int getYear() { return 0; }
    public double getPrice() { return 0.0; }
    public boolean isAvailable() { return false; }
    public String getCategory() { return null; }
    public String getBranch() { return null; }
    public String getUser() { return null; }

    @Override
    public String toString() {
        return "Car";
    }
}
