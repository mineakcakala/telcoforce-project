package com.mine.telcoforce.patterns.adapter;

//Adaptörümüz, YENİ sisteme (ModernBilling) uyum sağlar ama içinde ESKİ sistemi çalıştırır.
public class BillingAdapter implements ModernBilling {

 private LegacyBillingSystem legacySystem;

 public BillingAdapter(LegacyBillingSystem legacySystem) {
     this.legacySystem = legacySystem;
 }

 @Override
 public void calculateFatura(String fullPhoneNumber) {
     // 1. Yeni sistemden gelen tek parça numarayı (Örn: 05559998877) eski sistemin anlayacağı şekle çeviriyoruz (Parçalıyoruz)
     String alanKodu = fullPhoneNumber.substring(0, 4); // İlk 4 hane: 0555
     String numara = fullPhoneNumber.substring(4);      // Kalan haneler: 9998877

     System.out.println("[ADAPTER] Modern istek alındı ('" + fullPhoneNumber + "'). Eski sistemin diline çevriliyor...");

     // 2. Parçalanmış veriyi eski sisteme gönderiyoruz
     legacySystem.eskiUsulFaturaHesapla(alanKodu, numara);
 }
}
