package com.mine.telcoforce.config;

public class DatabasePool {
	
	
	
	//1. KURAL: kendi nesnemizin tek ve statik kopyasını (instance) içimizde gizlice tutuyoruz.
	private static DatabasePool instance;
	
	
	//2. KURAL: kurucu metodu(Constructor) 'private' yap!
	//dışardan kimse "new DatabasePool()" diyemez!!
	
	private DatabasePool () {
		//Bu yazı konsolde sadece ama sadece 1 kere çıkmalı!
		System.out.println("/n[SİSTEM UYARISI] Veritabanı Havuzu (DatabasePool) sıfırdan oluşturuldu! Ağır bir işlem yapılı...");
	}
	
	
	//3.KURAL: Dışarıdan açılan tek kapı(Global Access Point).
	//Buna "Lazy Initialization" (Tembel Başlatma) denir. Sadece ihtiyaç anında üretilir.
	public static DatabasePool getInstance() {
		//Eğer daha önce hiç üretilmemişse(ilk defa çağırılıyorsa) üret
		if(instance == null) {
			instance = new DatabasePool();
		}
		
		//Eğer daha önce üretilmişse ,RAM'deki o TEK kopyayı geri gönder
		return instance;
	}

	
	//Havuzun yapabileceği örnek bir iş (metod)
	public void executeQuery(String query) {
		System.out.println("[DB HAVUZU ] Sorgu çalıştırılıyor:" + query);
	}
}
