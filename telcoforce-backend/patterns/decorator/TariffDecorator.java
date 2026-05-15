package com.mine.telcoforce.patterns.decorator;


//Diğer tüm eklentilerin miras alacağı, "sarıcı" sınıfımız.
public abstract class TariffDecorator  implements Tariff{
	
	//Matruşka bebeğin içindeki asıl tarife (Koruma altında- protected)
	protected Tariff wrappedTariff;
	
	//ConstructoR (İçine sarılacak tarifeyi mecbur kılıyoruz)
	public TariffDecorator(Tariff tariff) {
		this.wrappedTariff=tariff;
	}

	
	@Override
	public String getDescription() {
		
		return wrappedTariff.getDescription();
	}

	@Override
	public double getCost() {
		
		return wrappedTariff.getCost();
	}
	
	
	

}
