package com.mine.telcoforce.patterns.strategy;

public class PostpaidStrategy implements BillingStrategy {
    @Override
    public double calculateFinalPrice(double rawPrice) {
        // Faturalı hatlara ay sonu faturasında %20 KDV ve %10 ÖİV (%30 vergi) eklenir.
        return rawPrice + (rawPrice * 0.30);
    }

    @Override
    public String getBillingDetails() {
        return "Faturalı Hat Seçimi (%30 Vergi Eklendi)";
    }
}