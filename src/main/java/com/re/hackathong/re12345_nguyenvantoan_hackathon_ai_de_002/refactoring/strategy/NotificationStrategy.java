package com.re.hackathong.re12345_nguyenvantoan_hackathon_ai_de_002.refactoring.strategy;

// Interface
public interface NotificationStrategy {
    void sendNotification(Patient patient, String message);
}

// Implementations
public class SmsNotificationStrategy implements NotificationStrategy {
    @Override
    public void sendNotification(Patient patient, String message) {
        System.out.println("Sending SMS to " + patient.getPhone() + " for " + message);
    }
}