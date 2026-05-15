package com.mine.telcoforce.patterns.decorator;

public class InternationalRoamingAddon extends TariffDecorator {

	public InternationalRoamingAddon(Tariff tariff) {
		super(tariff);
	
	}

	@Override
	public String getDescription() {
		
		return super.getDescription() + "+ Yurtdışı Arama Paketi";
	}

	@Override
	public double getCost() {
		
		return super.getCost() + 50.0; //Yurtdışı paketi için 50 TL ekle
	}

	
	
	
}
