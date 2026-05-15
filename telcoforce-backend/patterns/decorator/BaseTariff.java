package com.mine.telcoforce.patterns.decorator;



//En sade ,Eklentisiz standart tarife
public class BaseTariff implements Tariff {

	@Override
	public String getDescription() {
		
		return "Standart Tarife(1000 DK, 10 GB iNTERNET";
	}

	@Override
	public double getCost() {
	
		return 150.0; //Standart tarifenin baz fiyatı
 	}
	
	

}
