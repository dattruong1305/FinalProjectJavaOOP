package model;

import java.time.LocalDate;

public class Subscription {
    private Customer customer;
    private String subscriptionId;
    private String phoneNumber;
    private LocalDate registrationDate;
    public enum SubscriptionType {
        PREPAID,
        POSTPAID
    }
    private SubscriptionType subscriptionType;
    public enum Status {
        ACTIVE,
        CANCELLED
    }
    private Status status;
    public Subscription() {
        super();
    }
    public Subscription(Customer customer, String subscriptionId, String phoneNumber, LocalDate registrationDate, SubscriptionType subscriptionType, Status status) {
        setCustomer(customer);
        setSubscriptionId(subscriptionId);
        setPhoneNumber(phoneNumber);
        setRegistrationDate(registrationDate);
        setSubscriptionType(subscriptionType);
        setStatus(status);
    }
    public void setCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("Error: Customer cannot be null!");
            return;
        }
        this.customer = customer;
    }
    public void setSubscriptionId(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return;
        }
        this.subscriptionId = subscriptionId.trim();
    }
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            System.out.println("Error: Phone number cannot be empty!");
            return;
        }
        this.phoneNumber = phoneNumber.trim();
    }
    public void setRegistrationDate(LocalDate registrationDate) {
        if (registrationDate == null) {
            System.out.println("Error: Registration date cannot be null!");
            return;
        }
        this.registrationDate = registrationDate;
    }
    public void setSubscriptionType(SubscriptionType subscriptionType) {
        if (subscriptionType == null) {
            System.out.println("Error: Subscription type cannot be null!");
            return;
        }
        this.subscriptionType = subscriptionType;
    }
    public void setStatus(Status status) {
        if (status == null) {
            System.out.println("Error: Status cannot be null!");
            return;
        }
        this.status = status;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }
    public Customer getCustomer() {
        return this.customer;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public LocalDate getRegistrationDate() {
        return this.registrationDate;
    }
    public SubscriptionType getSubscriptionType() {
        return this.subscriptionType;
    }
    public Status getStatus() {
        return this.status;
    }
    public void register(){
        if(this.status == Status.ACTIVE){
            System.out.println("Subscription is already active.");
            return;
        }
        this.status = Status.ACTIVE;
        this.registrationDate = LocalDate.now();
        System.out.println("Subscription registered successfully.");
        System.out.println("Subscription ID: " + this.subscriptionId);
        System.out.println("Phone Number: " + this.phoneNumber);
        System.out.println("Registration Date: " + this.registrationDate);

    }
    public void cancel(){
        if(this.status == Status.CANCELLED){
            System.out.println("Subscription is already cancelled.");
            return;
        }
        this.status = Status.CANCELLED;
        System.out.println("Subscription cancelled successfully.");
    }
    public void displaySubInfo() {
        System.out.println("--------------------");
        System.out.println("Subscription ID: " + this.subscriptionId);
        System.out.println("Phone Number: " + this.phoneNumber);
        System.out.println("Registration Date: " + this.registrationDate);
        System.out.println("Subscription Type: " + this.subscriptionType);
        System.out.println("Status: " + this.status);
    }
}
