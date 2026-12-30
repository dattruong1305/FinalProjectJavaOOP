package service;

import dao.BillingDAO;
import model.Bill;

public class BillingService {
    private final BillingDAO billingDAO = new BillingDAO();

    public void addBill(Bill bill){
        billingDAO.addBill(bill);
    }
    public void removeBillById(String billId){
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        billingDAO.removeBillById(billId);
    }
    public void findBillById(String billId){
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        Bill bill = billingDAO.findBillById(billId);
        if (bill != null) bill.displayBillInfo();
        else System.out.println("Bill not found.");
    }
    public void findBillBySubscriptionId(String subscriptionId){
        if (subscriptionId == null || subscriptionId.trim().isEmpty()) {
            System.out.println("Error: Subscription ID cannot be empty!");
            return;
        }
        java.util.ArrayList<Bill> bills = billingDAO.findBillsBySubscriptionId(subscriptionId);
        if (bills == null || bills.isEmpty()) System.out.println("No bills found.");
    }
    public void updateBill(Bill bill){
        billingDAO.updateBill(bill);
    }
    public void payBill(String billId){
        if (billId == null || billId.trim().isEmpty()) {
            System.out.println("Error: Bill ID cannot be empty!");
            return;
        }
        billingDAO.payBill(billId);
    }
    public void displayALLBills(){
        billingDAO.getALLBills();
    }
    
}
