package com.mine.telcoforce.patterns.decorator;

public class SpotifyAddon  extends TariffDecorator{

	public SpotifyAddon(Tariff tariff) {
		super(tariff);
		
	}

	@Override
	public String getDescription() {
		//İçerdeki paketin adını al ,sonuna Spotify ekle
		return super.getDescription() + " + Premium Spotify";
	}

	@Override
	public double getCost() {
		// İçerdeki paketin fiyatını al ,üstüne 30 TL ekle
		return super.getCost() +30.0;
	}
	
	

}
