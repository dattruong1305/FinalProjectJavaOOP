package dao;

import model.Bill;
import model.Subscription;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class BillingDAO {
    private SubscriptionDAO subscriptionDAO = new SubscriptionDAO();

    public void addBill(Bill bill) {
        if (bill == null) {
            System.out.println("Error: Bill cannot be null!");
            return;
        }
        String sql = "INSERT INTO bills (bill_id, subscription_id, amount, billing_date, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, bill.getBillId());
            pstmt.setString(2, bill.getSubscription().getSubscriptionId());
            pstmt.setDouble(3, bill.getAmount());
            pstmt.setDate(4, Date.valueOf(bill.getBillingDate()));
            pstmt.setString(5, bill.getStatus().name());
            pstmt.executeUpdate();
            System.out.println("Bill added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error adding bill: " + e.getMessage());
        }
    }

    public Bill findBillById(String billId) {
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return null;
        }
        String sql = "SELECT * FROM bills WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, billId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Subscription subscription = subscriptionDAO.findSubscriptionById(rs.getString("subscription_id"));
                return new Bill(rs.getString("bill_id"), subscription, rs.getDouble("amount"), rs.getDate("billing_date").toLocalDate(), Bill.Status.valueOf(rs.getString("status")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error finding bill: " + e.getMessage());
        }
        return null;
    }

    public void payBill(String billId) {
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        String sql = "UPDATE bills SET status = ? WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, Bill.Status.PAID.name()); // Cái này để làm gì?
            pstmt.setString(2, billId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Bill with ID " + billId + " has been paid.");
            } else {
                System.out.println("Bill with ID " + billId + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error paying bill: " + e.getMessage());
        }
    }
    
    public ArrayList<Bill> findBillsBySubscriptionId(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return null;
        }
        String sql = "SELECT * FROM bills WHERE subscription_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, subscriptionId);
            ResultSet rs = pstmt.executeQuery();
            ArrayList<Bill> bills = new ArrayList<>();
            while (rs.next()) {
                Subscription subscription = subscriptionDAO.findSubscriptionById(rs.getString("subscription_id"));
                bills.add(new Bill(rs.getString("bill_id"), subscription, rs.getDouble("amount"), rs.getDate("billing_date").toLocalDate(), Bill.Status.valueOf(rs.getString("status"))));
            }
            if (bills.isEmpty()) {
                System.out.println("No bills found for subscription ID " + subscriptionId);
                return null;
            } else {
                System.out.println("Bills for subscription ID " + subscriptionId + ":");
                for (Bill bill : bills) {
                    System.out.println(bill);
                }
                return bills;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error finding bills: " + e.getMessage());
        }
        return null;
    }

    public void updateBill(Bill bill) {
        if (bill == null) {
            System.out.println("Error: Bill cannot be null!");
            return;
        }
        String sql = "UPDATE bills SET subscription_id = ?, amount = ?, billing_date = ?, status = ? WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, bill.getSubscription().getSubscriptionId());
            pstmt.setDouble(2, bill.getAmount());
            pstmt.setDate(3, Date.valueOf(bill.getBillingDate()));
            pstmt.setString(4, bill.getStatus().name());
            pstmt.setString(5, bill.getBillId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Bill updated successfully: " + bill);
            } else {
                System.out.println("Bill with ID " + bill.getBillId() + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error updating bill: " + e.getMessage());
        }
    }

    public void removeBillById(String billId) {
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        String sql = "DELETE FROM bills WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, billId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Bill with ID " + billId + " removed.");
            } else {
                System.out.println("Bill with ID " + billId + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error removing bill: " + e.getMessage());
        }
    }

    public ArrayList<Bill> getALLBills() {
        String sql = "SELECT * FROM bills";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            ArrayList<Bill> bills = new ArrayList<>();
            while (rs.next()) {
                Subscription subscription = subscriptionDAO.findSubscriptionById(rs.getString("subscription_id"));
                bills.add(new Bill(rs.getString("bill_id"), subscription, rs.getDouble("amount"), rs.getDate("billing_date").toLocalDate(), Bill.Status.valueOf(rs.getString("status"))));
            }
            if (bills.isEmpty()) {
                System.out.println("No bills found.");
                return null;
            } else {
                System.out.println("All bills:");
                for (Bill bill : bills) {
                    System.out.println(bill);
                }
                return bills;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error retrieving all bills: " + e.getMessage());
        }
        return null;
    }
}
