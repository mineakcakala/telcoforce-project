package com.mine.telcoforce.patterns.decorator;

public class GamerAddon extends TariffDecorator {

	public GamerAddon(Tariff tariff) {
		super(tariff);
		
	}

	@Override
	public String getDescription() {
		
		return super.getDescription() + " + Sınırsız Oyun & Twitch (Gamer Pass)";
	}

	@Override
	public double getCost() {
		
		return super.getCost() + 45.0; // Gamer paketi 45 TL;
	}

	
	
}
