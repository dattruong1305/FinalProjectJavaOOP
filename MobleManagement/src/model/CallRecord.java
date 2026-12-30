package model;

import java.time.Duration;
import java.time.LocalDateTime;

public class CallRecord {
    private String callId;
    private Subscription subscription;
    private LocalDateTime callStartTime;
    private LocalDateTime callEndTime;
    private double callDuration;
    public CallRecord() {
        super();
    }
    public CallRecord(String callId, Subscription subscription, LocalDateTime callStartTime, LocalDateTime callEndTime) {
        setCallId(callId);
        setSubscription(subscription);
        setCallStartTime(callStartTime);
        setCallEndTime(callEndTime);
        calculateCallDuration();
    }
    public void setCallId(String callId) {
        if (callId == null || callId.trim().isEmpty()) {
            System.out.println("Error: Call ID cannot be empty!");
            return;
        }
        this.callId = callId.trim();
    }
    public void setSubscription(Subscription subscription) {
        if (subscription == null) {
            System.out.println("Error: Subscription cannot be null!");
            return;
        }
        this.subscription = subscription;
    }
    public void setCallStartTime(LocalDateTime callStartTime) {
        if (callStartTime == null) {
            System.out.println("Error: Call start time cannot be null!");
            return;
        }
        this.callStartTime = callStartTime;
    }
    public void setCallEndTime(LocalDateTime callEndTime) {
        if (callEndTime == null) {
            System.out.println("Error: Call end time cannot be null!");
            return;
        }
        this.callEndTime = callEndTime;
    }
    public String getCallId() {
        return this.callId;
    }
    public Subscription getSubscription() {
        return this.subscription;
    }
    public LocalDateTime getCallStartTime() {
        return this.callStartTime;
    }
    public LocalDateTime getCallEndTime() {
        return this.callEndTime;
    }
    public double getCallDuration() {
        return this.callDuration;
    }
    private void calculateCallDuration() {
        if (callStartTime != null && callEndTime != null && !callEndTime.isBefore(callStartTime)) {
            this.callDuration = Duration.between(callStartTime, callEndTime).toMillis() / 60000.0;
        } else {
            this.callDuration = 0;
        }
    }
    public void displayCallInfo() {
        System.out.println("--------------------");
        System.out.println("Call ID: " + this.callId);
        System.out.println("Subscription ID: " + this.subscription.getSubscriptionId());
        System.out.println("Call Start Time: " + this.callStartTime);
        System.out.println("Call End Time: " + this.callEndTime);
        System.out.println("Call Duration (minutes): " + this.callDuration);
    }
}       
