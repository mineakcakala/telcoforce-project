package com.mine.telcoforce.patterns.decorator;

public class SocialMediaAddon extends TariffDecorator {

	public SocialMediaAddon(Tariff tariff) {
		super(tariff);
		
	}

	@Override
	public String getDescription() {
		return super.getDescription() + "Sınırsız Sosyal Medya (Insta/X/TikTok)";
	}

	@Override
	public double getCost() {
		
		return super.getCost() + 40.0; //Sosyal medya paketi 40 TL
	}

	
	
	
}
