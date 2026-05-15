package com.mine.telcoforce.patterns.strategy;

public class PrepaidStrategy implements BillingStrategy {
    @Override
    public double calculateFinalPrice(double rawPrice) {
        // Faturasız hatlar vergiyi TL yüklerken peşin ödediği için ekstra vergi eklenmez.
        // Hatta teşvik amaçlı %5 indirim yapalım!
        return rawPrice - (rawPrice * 0.05); 
    }

    @Override
    public String getBillingDetails() {
        return "Faturasız Hat Seçimi (Vergi Yok, %5 Peşin İndirimi Uygulandı)";
    }
}