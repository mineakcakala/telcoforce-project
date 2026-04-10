package com.mine.telcoforce.patterns.composite;

//Hem tekil yaprakların (Bireysel) hem de dalların (Şirket) ortak arayüzü
public interface AccountComponent {
 void showAccountDetails();   // Detayları göster
 double calculateTotalBill(); // Faturayı hesapla
}
