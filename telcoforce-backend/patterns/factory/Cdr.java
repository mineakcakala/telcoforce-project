package com.mine.telcoforce.patterns.factory;

public interface Cdr {
	//Kayıt oluşturma metodu(Telefon no ,Hedef/İşlem ,Miktar)
	
	void generateRecord(String phoneNumber,String target, int amount);

}
