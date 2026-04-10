package com.mine.telcoforce.patterns.adapter;

//Yeni nesil sistemimiz fatura hesaplamak için sadece tek parça bir String bekliyor.
public interface ModernBilling {
 void calculateFatura(String fullPhoneNumber);
}
