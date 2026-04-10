package com.mine.telcoforce.patterns.observer;

public interface UsageObserver {
	
	//Yayıncıdan (Subject) bir olay geldiğinde bu metod tetiklenecek
	void update(String phoneNumber ,String eventMessage);

}
