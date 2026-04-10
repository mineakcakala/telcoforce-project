package com.mine.telcoforce.patterns.observer;

//Yayıncı (Subject) Arayüzü
public interface UsageSubject {
	void addObserver(UsageObserver Observer); // Dinleyici ekle
	void removeObserver(UsageObserver observer); // Dinleyici çıkar
	void notifyObserver(String phoneNumber, String eventMessage); //Herkese haber ver
	

}
