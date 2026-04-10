package com.mine.telcoforce.patterns.factory;

public class DataCdr  implements Cdr{

	@Override
	public void generateRecord(String phoneNumber, String target, int amount) {
		System.out.println("[CDR FABRİKASI-DATA] " +phoneNumber + "numaralı abone ," + 
	target +" uygulamasında " + amount + "MB internet kullanıldı.");
	}

	
	
	
}
