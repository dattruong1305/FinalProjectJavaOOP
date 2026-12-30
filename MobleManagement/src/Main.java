import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import service.BillingService;
import service.CustomerService;
import service.SubscriptionService;
import util.DBConnection;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static CustomerService customerService = new CustomerService();
    private static SubscriptionService subscriptionService = new SubscriptionService();
    private static BillingService billingService = new BillingService();
    
    public static void testConnection() {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Database connection successful!");
            } else {
                System.out.println("Failed to connect to the database.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error connecting to the database: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        testConnection();
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Find Customer");
            System.out.println("3. Update Customer");
            System.out.println("4. Remove Customer");
            System.out.println("5. Display All Customers");
            System.out.println("0. Back");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    customerService.addCustomer();
                    break;
                case 2:
                    customerService.findCustomer();
                    break;
                case 3:
                    customerService.updateCustomer();
                    break;
                case 4:
                    customerService.removeCustomer();
                    break;
                case 5:
                    customerService.displayAllCustomers();
                    break;
                case 0:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }   
        } while (choice != 0);
    }
} 