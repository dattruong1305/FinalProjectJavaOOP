package service;

import dao.CustomerDAO;
import java.util.ArrayList;
import java.util.Scanner;
import model.Customer;

public class CustomerService {
    private ArrayList<Customer> customers;
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final Scanner scanner = new Scanner(System.in);
    public CustomerService() {
        customers = new ArrayList<>();
    }
    public void addCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("Error: Customer cannot be null!");
            return;
        }
        customers.add(customer);
    }
    public Customer findCustomerById(String customerId) {
        if (customerId == null || customerId.trim().isEmpty()) {
            System.out.println("Error: Customer ID cannot be empty!");
            return null;
        }
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(customerId.trim())) {
                System.out.println("Customer found: " + customer);
                customer.displayInfo();
                return customer;
            }
        }
        System.out.println("Customer with ID " + customerId + " not found.");
        return null;
    }
    public Customer findCustomerByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Customer name cannot be empty!");
            return null;
        }
        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name.trim())) {
                System.out.println("Customer found: " + customer);
                customer.displayInfo();
                return customer;
            }
        }
        System.out.println("Customer with name " + name + " not found.");
        return null;
    }
    public void removeCustomerById(String customerId) {
        if (customerId == null || customerId.trim().isEmpty()) {
            System.out.println("Error: Customer ID cannot be empty!");
            return;
        }
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId().equals(customerId.trim())) {
                customers.remove(i);
                System.out.println("Customer with ID " + customerId + " removed.");
                return;
            }
        }
        System.out.println("Customer with ID " + customerId + " not found.");
    }
    public void updateCustomer(Customer updatedCustomer) {
        if (updatedCustomer == null) {
            System.out.println("Error: Updated customer cannot be null!");
            return;
        }
        ArrayList<Customer> customers1 = customers;
        for (int i = 0; i < customers1.size(); i++) {
            if (customers1.get(i).getCustomerId().equals(updatedCustomer.getCustomerId())) {
                if (updatedCustomer.getCustomerId() == null || updatedCustomer.getCustomerId().trim().isEmpty()) {
                    System.out.println("Error: Customer ID cannot be empty!");
                    return;
                }
                customers1.set(i, updatedCustomer);
                System.out.println("Customer with ID " + updatedCustomer.getCustomerId() + " updated.");
                return;
            }
        }
        System.out.println("Customer with ID " + updatedCustomer.getCustomerId() + " not found.");
    }
    public void displayAllCustomers() {
        ArrayList<Customer> dbCustomers = customerDAO.getAllCustomers();
        if (dbCustomers.isEmpty()) {
            System.out.println("No customers to display.");
            return;
        }
        for (Customer customer : dbCustomers) {
            customer.displayInfo();
        }
    }
    public void addCustomer() {
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Phone number: ");
        String phone = scanner.nextLine().trim();

        Customer customer = new Customer();
        customer.setCustomerId(id);
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhoneNumber(phone);
        customerDAO.addCustomer(customer);
    }
    public void findCustomer() {
        System.out.println("1. Find by ID");
        System.out.println("2. Find by name");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();
        if ("1".equals(choice)) {
            System.out.print("Customer ID: ");
            Customer customer = customerDAO.findCustomerById(scanner.nextLine().trim());
            if (customer == null) System.out.println("Customer not found.");
            else customer.displayInfo();
        } else if ("2".equals(choice)) {
            System.out.print("Name: ");
            ArrayList<Customer> matches = customerDAO.findCustomerByName(scanner.nextLine().trim());
            if (matches.isEmpty()) System.out.println("Customer not found.");
            else for (Customer customer : matches) customer.displayInfo();
        } else {
            System.out.println("Invalid choice.");
        }
    }
    public void updateCustomer() {
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        Customer customer = customerDAO.findCustomerById(id);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }
        System.out.print("Name [" + customer.getName() + "]: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email [" + customer.getEmail() + "]: ");
        String email = scanner.nextLine().trim();
        System.out.print("Phone [" + customer.getPhoneNumber() + "]: ");
        String phone = scanner.nextLine().trim();
        if (!name.isEmpty()) customer.setName(name);
        if (!email.isEmpty()) customer.setEmail(email);
        if (!phone.isEmpty()) customer.setPhoneNumber(phone);
        customerDAO.updateCustomer(customer);
    }
    public void removeCustomer() {
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        customerDAO.removeCustomerById(id);
    }
}
