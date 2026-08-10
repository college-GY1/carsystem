import java.util.Scanner;

public class CarSystem {
    private User[] users;
    private Car[] cars;
    private Location[] locations;
    private User currentUser;

    public CarSystem() {
        this.users = new User[100];
        this.cars = new Car[100];
        this.locations = new Location[20];
        this.currentUser = null;
        // TODO: Initialize hardcoded locations
    }

    public boolean signUp(Scanner scanner) {
        // TODO: Implement sign up logic with input validation loops
        return false;
    }

    public boolean signIn(Scanner scanner) {
        // TODO: Implement sign in logic
        return false;
    }

    public boolean logout() {
        // TODO: Implement logout logic
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String printAllCars() {
        // TODO: Implement print all cars
        return null;
    }

    public String printUserCars() {
        // TODO: Implement print user cars
        return null;
    }

    public boolean removeCar(Scanner scanner) {
        // TODO: Implement remove car logic with array shift
        return false;
    }

    public void addCar(Scanner scanner) {
        // TODO: Implement add car logic
    }
}
