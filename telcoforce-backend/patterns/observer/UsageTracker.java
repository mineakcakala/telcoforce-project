package com.mine.telcoforce.patterns.observer;

import java.util.ArrayList;
import java.util.List;


//Bu sınıf bizim "Yayıncımız" (Subject). Kotayı takip eder , sınırı aşan olursa bağırır!
public class UsageTracker implements UsageSubject {

	//Sistemi dinleyenleri (SMS Modülü, Email Modülü vs.) tutlduğu liste
	private List<UsageObserver> observers = new ArrayList<UsageObserver>();
	
	@Override
	public void addObserver(UsageObserver Observer) {
			observers.add(Observer); //Yeni bir dinleyici modülü ekle
	}

	@Override
	public void removeObserver(UsageObserver observer) {
		
		observers.remove(observer); //Dinleyiciyi sistemden çıkar
		
	}

	@Override
	public void notifyObserver(String phoneNumber, String eventMessage) {
		//Listemizdeki TÜM dinleyicilere tek tek haber veriyoruz
		for(UsageObserver observer : observers) {
			observer.update(phoneNumber, eventMessage);
		}
	}
	
	 
	//Abone her arama yaptığında bu metod çalışacak
	public void trackUsage(String phoneNumber, int usedMinutes, int totalQuota) {
		
		System.out.println("[KOTA TAKİP MERKEZİ] " + phoneNumber + "numaralı hat " + usedMinutes + "dk kullandı.");

		// Eğer kullanım toplam kotanın %80 'ine ulaştıysa veya geçtiyse ALARM VER!
		if(usedMinutes >= (totalQuota * 0.8)) {
			String mesaj = "DİKKAT !  Kotanızın %80'ine ulaştınız .(Kullanılan :" + usedMinutes + "/" + totalQuota + "DK)";
			notifyObserver(phoneNumber, mesaj); // Dinleyicileri (Observer) tetikliyoruz!
		}
	}
	
	

}
