package com.re.hackathong.re12345_nguyenvantoan_hackathon_ai_de_002.refactoring;

public class ClinicBillingService {

    // Áp dụng DIP: Phụ thuộc vào interface, được tiêm qua constructor
    private final NotificationService notificationService;

    public ClinicBillingService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Áp dụng OCP & SRP: Truyền Strategy từ bên ngoài vào thay vì hardcode if-else
    public Invoice calculateAndPay(Patient patient, VisitRecord visit,
                                   InsuranceStrategy insurance,
                                   PaymentGateway paymentGateway) {

        if (!patient.isActive()) {
            throw new RuntimeException("Patient record locked");
        }

        // Trách nhiệm 1: Tính phí cơ bản (có thể tách ra class riêng nếu phức tạp)
        double totalFee = calculateBaseFee(visit);

        // Trách nhiệm 2: Tính bảo hiểm (Strategy Pattern)
        if (insurance != null) {
            totalFee = insurance.applyDiscount(totalFee);
        }

        // Trách nhiệm 3: Thanh toán (Strategy Pattern)
        paymentGateway.processPayment(totalFee);

        // Trách nhiệm 4: Thông báo (Dependency Injection)
        notificationService.sendBillingInfo(patient, "Payment completed");

        return new Invoice(patient, totalFee, "PAID");
    }

    private double calculateBaseFee(VisitRecord visit) {
        double totalFee = visit.getBaseFee();
        for (ServiceItem item : visit.getExtraServices()) {
            totalFee += item.getFee();
        }
        return totalFee;
    }
}