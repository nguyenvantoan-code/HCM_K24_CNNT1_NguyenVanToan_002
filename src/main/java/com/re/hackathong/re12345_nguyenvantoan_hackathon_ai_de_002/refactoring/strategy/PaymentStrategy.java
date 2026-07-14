package com.re.hackathong.re12345_nguyenvantoan_hackathon_ai_de_002.refactoring.strategy;

// Interface
public interface PaymentStrategy {
    void processPayment(double amount);
}

// Implementations
public class VNPayStrategy implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Routing to VNPay Health portal... Amount: " + amount);
    }
}

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Print receipt for counter... Amount: " + amount);
    }
}