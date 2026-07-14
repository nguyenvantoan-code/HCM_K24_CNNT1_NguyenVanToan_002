package com.re.hackathong.re12345_nguyenvantoan_hackathon_ai_de_002.refactoring.strategy;

// Interface
public interface InsuranceStrategy {
    double calculateFinalFee(double totalFee);
}

// Implementations
public class BhytInsuranceStrategy implements InsuranceStrategy {
    @Override
    public double calculateFinalFee(double totalFee) {
        return totalFee * 0.2;
    }
}

public class BaoVietInsuranceStrategy implements InsuranceStrategy {
    @Override
    public double calculateFinalFee(double totalFee) {
        return totalFee - 500000;
    }
}

// Có thể tạo thêm một chiến lược mặc định khi không có bảo hiểm
public class NoInsuranceStrategy implements InsuranceStrategy {
    @Override
    public double calculateFinalFee(double totalFee) {
        return totalFee;
    }
}