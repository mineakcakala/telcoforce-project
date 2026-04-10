package com.mine.telcoforce.patterns.strategy;

public interface BillingStrategy {
    double calculateFinalPrice(double rawPrice); // Ham fiyatı alıp son fiyatı döner
    String getBillingDetails(); // Ekrana basılacak özel mesaj
}