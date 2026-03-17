import java.util.ArrayList;
import java.util.Scanner;

// Class to represent a customer booking
class Customer {
    private String name;
    private int roomNumber;
    private int nights;

    public Customer(String name, int roomNumber, int nights) {
        this.name = name;
        this.roomNumber = roomNumber;
        this.nights = nights;
    }

    public String getName() {
        return name;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getNights() {
        return nights;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Room Number: " + roomNumber + ", Nights: " + nights;
    }
}

public class HotelManagement {

    private static ArrayList<Customer> bookings = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Method to add a booking
    public static void addBooking() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter room number: ");
        int roomNumber = scanner.nextInt();
        System.out.print("Enter number of nights: ");
        int nights = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        Customer customer = new Customer(name, roomNumber, nights);
        bookings.add(customer);
        System.out.println("Booking added successfully!");
    }

    // Method to display all bookings
    public static void displayBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("All Bookings:");
        for (Customer c : bookings) {
            System.out.println(c);
        }
    }

    // Method to search a customer by name
    public static void searchCustomer() {
        System.out.print("Enter customer name to search: ");
        String name = scanner.nextLine();
        boolean found = false;
        for (Customer c : bookings) {
            if (c.getName().equalsIgnoreCase(name)) {
                System.out.println("Customer Found: " + c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Customer not found.");
        }
    }

    // Method to delete a booking by room number
    public static void deleteBooking() {
        System.out.print("Enter room number to delete booking: ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine(); // consume newline
        boolean removed = bookings.removeIf(c -> c.getRoomNumber() == roomNumber);
        if (removed) {
            System.out.println("Booking removed successfully!");
        } else {
            System.out.println("No booking found with that room number.");
        }
    }

    // Main menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Add Booking");
            System.out.println("2. Display All Bookings");
            System.out.println("3. Search Customer");
            System.out.println("4. Delete Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBooking();
                    break;
                case 2:
                    displayBookings();
                    break;
                case 3:
                    searchCustomer();
                    break;
                case 4:
                    deleteBooking();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}