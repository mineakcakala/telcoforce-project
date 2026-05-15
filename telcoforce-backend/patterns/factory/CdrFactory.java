package com.mine.telcoforce.patterns.factory;

public class CdrFactory {
	
	//Fabrikamızın üretim bandı. Dışarıdan sadece İHTİYAÇ (type) söylenir,o nesneyi üretip verir.

	public static Cdr createCdr(String type) {
		
		
		if(type == null || type.isEmpty()) {
			return null;	
		}
		
		
		//Siparişe göre doğru nesneyi (ürünü) 'new' ile yaratıp gönderiyoruz
		switch (type.toUpperCase()) {
		case "VOICE" :
			return new VoiceCdr();
		case "SMS":
			return new SmsCdr();
		case "DATA":
			return new DataCdr();
			
		default:
			throw new IllegalArgumentException("Bilinmeyen CDR tipi siparişi:" + type);
		}
	}
	
	
}
