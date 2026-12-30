package model;

import java.time.LocalDate;

public class Bill {
    private String billId;
    private Subscription subscription;
    private double amount;
    private LocalDate billingDate;
    public enum Status {
        UNPAID,
        PAID
    }
    private Status status;
    public Bill() {
        super();
    }
    public Bill(String billId, Subscription subscription, double amount, LocalDate billingDate, Status status) {
        setBillId(billId);
        setSubscription(subscription);
        setAmount(amount);
        setBillingDate(billingDate);
        setStatus(status);
    }
    public void setBillId(String billId) {
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        this.billId = billId.trim();
    }
    public void setAmount(double amount) {
        if (amount < 0) {
            System.out.println("Error: Amount cannot be negative!");
            return;
        }
        this.amount = amount;
    }
    public void setBillingDate(LocalDate billingDate) {
        if (billingDate == null) {
            System.out.println("Error: Billing date cannot be null!");
            return;
        }
        this.billingDate = billingDate;
    }
    public void setStatus(Status status) {
        if (status == null) {
            System.out.println("Error: Bill status cannot be null!");
            return;
        }
        this.status = status;
    }
    public void setPaymentStatus(boolean paymentStatus) {
        this.status = paymentStatus ? Status.PAID : Status.UNPAID;
    }
    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }
    public String getBillId() {
        return this.billId;
    }
    public Subscription getSubscription() {
        return this.subscription;
    }
    public double getAmount() {
        return this.amount;
    }
    public LocalDate getBillingDate() {
        return this.billingDate;
    }
    public Status getStatus() {
        return this.status;
    }
    public boolean getPaymentStatus() {
        return this.status == Status.PAID;
    }
    public double calculateTotalAmount() {
        double totalAmount = this.amount;
        if (this.subscription != null && this.subscription.getSubscriptionType() == Subscription.SubscriptionType.POSTPAID) {
            totalAmount += 10; // Add a fixed fee for postpaid subscriptions
        }
        return totalAmount;
    }
    public void payBill() {
        if (this.status == Status.PAID) {
            System.out.println("Bill has already been paid.");
            return;
        }
        this.status = Status.PAID;
        System.out.println("Bill payment successful.");
    }
    public boolean isPaid() {
        return this.status == Status.PAID;
    }
    public void displayBillInfo() {
        System.out.println("Bill ID: " + this.billId);
        System.out.println("Amount: " + this.amount);
        System.out.println("Billing Date: " + this.billingDate);
        System.out.println("Payment Status: " + this.status);
        if (this.subscription != null) {
            this.subscription.displaySubInfo();
        }
    }

}
