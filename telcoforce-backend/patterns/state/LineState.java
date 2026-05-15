package com.mine.telcoforce.patterns.state;

public interface LineState {
	// Abone internet kullanmak istediğinde çalışacak metod
    void useInternet(double gbAmount);
    
    // Abone arama yapmak istediğinde çalışacak metod
    void makeCall(String targetNumber);
    
}