package dao;

import model.Subscription;
import model.Customer;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class SubscriptionDAO {
    private CustomerDAO customerDAO = new CustomerDAO();

    public void addSubscription(Subscription subscription) {
        if (subscription == null) {
            System.out.println("Error: Subscription cannot be null!");
            return;
        }
        String sql = "INSERT INTO subscriptions (customer_id, subscription_id, phone_number, registration_date, subscription_type, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, subscription.getCustomer().getCustomerId());
            pstmt.setString(2, subscription.getSubscriptionId());
            pstmt.setString(3, subscription.getPhoneNumber());
            pstmt.setDate(4, Date.valueOf(subscription.getRegistrationDate()));
            pstmt.setString(5, subscription.getSubscriptionType().name());
            pstmt.setString(6, subscription.getStatus().name());
            pstmt.executeUpdate();
            System.out.println("Subscription added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error adding subscription: " + e.getMessage());
        }
    }

    public Subscription findSubscriptionById(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return null;
        }
        String sql = "SELECT * FROM subscriptions WHERE subscription_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, subscriptionId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Customer customer = customerDAO.findCustomerById(rs.getString("customer_id"));
                return new Subscription(customer, rs.getString("subscription_id"), rs.getString("phone_number"), rs.getDate("registration_date").toLocalDate(), Subscription.SubscriptionType.valueOf(rs.getString("subscription_type")), Subscription.Status.valueOf(rs.getString("status")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error finding subscription: " + e.getMessage());
        }
        return null;
    }
    public Subscription findSubscriptionByPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            System.out.println("Error: Phone number cannot be empty!");
            return null;
        }
        String sql = "SELECT * FROM subscriptions WHERE phone_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phoneNumber);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Customer customer = customerDAO.findCustomerById(rs.getString("customer_id"));
                return new Subscription(customer, rs.getString("subscription_id"), rs.getString("phone_number"), rs.getDate("registration_date").toLocalDate(), Subscription.SubscriptionType.valueOf(rs.getString("subscription_type")), Subscription.Status.valueOf(rs.getString("status")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error finding subscription: " + e.getMessage());
        }
        return null;
    }
    public void updateSubscription(Subscription subscription) {
        if (subscription == null) {
            System.out.println("Error: Subscription cannot be null!");
            return;
        }
        String sql = "UPDATE subscriptions SET customer_id = ?, subscription_id = ?, phone_number = ?, registration_date = ?, subscription_type = ?, status = ? WHERE subscription_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, subscription.getCustomer().getCustomerId());
            pstmt.setString(2, subscription.getSubscriptionId());
            pstmt.setString(3, subscription.getPhoneNumber());
            pstmt.setDate(4, Date.valueOf(subscription.getRegistrationDate()));
            pstmt.setString(5, subscription.getSubscriptionType().name());
            pstmt.setString(6, subscription.getStatus().name());
            pstmt.setString(7, subscription.getSubscriptionId());
            pstmt.executeUpdate();
            System.out.println("Subscription updated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error updating subscription: " + e.getMessage());
        }
    }
    public void removeSubscriptionById(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return;
        }
        String sql = "DELETE FROM subscriptions WHERE subscription_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, subscriptionId);
            pstmt.executeUpdate();
            System.out.println("Subscription removed successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error removing subscription: " + e.getMessage());
        }
    }
    public ArrayList<Subscription> getAllSubscriptions() {
        ArrayList<Subscription> subscriptions = new ArrayList<>();
        String sql = "SELECT * FROM subscriptions";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Customer customer = customerDAO.findCustomerById(rs.getString("customer_id"));
                subscriptions.add(new Subscription(customer, rs.getString("subscription_id"), rs.getString("phone_number"), rs.getDate("registration_date").toLocalDate(), Subscription.SubscriptionType.valueOf(rs.getString("subscription_type")), Subscription.Status.valueOf(rs.getString("status"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error fetching subscriptions: " + e.getMessage());
        }
        return subscriptions;
    }
}
