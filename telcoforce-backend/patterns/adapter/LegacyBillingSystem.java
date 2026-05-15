package com.mine.telcoforce.patterns.adapter;

//Yıllar önce yazılmış ESKİ sistem. Dokunulması tehlikeli ve yasak!
public class LegacyBillingSystem {
 
 // Dikkat et, bu eski kod numarayı iki parça (Alan kodu ve Numara) olarak istiyor.
 public void eskiUsulFaturaHesapla(String alanKodu, String telefonNumarasi) {
     System.out.println("[ESKİ SİSTEM] Fatura hesaplanıyor... Alan Kodu: " + alanKodu + " | Numara: " + telefonNumarasi);
     System.out.println("[ESKİ SİSTEM] İşlem başarılı. Fatura: 340 TL");
 }
}
