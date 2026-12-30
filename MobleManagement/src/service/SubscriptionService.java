package service;

import model.Subscription;
import dao.SubscriptionDAO;
import java.util.ArrayList;

public class SubscriptionService {
    private final SubscriptionDAO subscriptionDAO = new SubscriptionDAO();

    public void addSubscription(Subscription subscription) {
        subscriptionDAO.addSubscription(subscription);
    }
    public void removeSubscriptionById(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return;
        }
        subscriptionDAO.removeSubscriptionById(subscriptionId);
    }
    public void findSubscriptionById(String subscriptionId) {
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return;
        }
        Subscription subscription = subscriptionDAO.findSubscriptionById(subscriptionId);
        if (subscription != null) subscription.displaySubInfo();
        else System.out.println("Subscription not found.");
    }
    public void findSubscriptionByPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            System.out.println("Error: Phone number cannot be empty!");
            return;
        }
        Subscription subscription = subscriptionDAO.findSubscriptionByPhoneNumber(phoneNumber);
        if (subscription != null) subscription.displaySubInfo();
        else System.out.println("Subscription not found.");
    }
    public void updateSubscription(Subscription subscription) {
        if (subscription == null) {
            System.out.println("Error: Subscription cannot be null!");
            return;
        }
        subscriptionDAO.updateSubscription(subscription);
    }
    public void displaySubscriptionInfo(Subscription subscription) {
        if (subscription == null) {
            System.out.println("Error: Subscription cannot be null!");
            return;
        }
        // Logic to display subscription information
    }
    
}
