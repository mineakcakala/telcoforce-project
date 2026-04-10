package com.mine.telcoforce.patterns.factory;

public class SmsCdr implements Cdr {

	@Override
	public void generateRecord(String phoneNumber, String target, int amount) {
		System.out.println("[CDR FABRİKASI-SMS]" + phoneNumber +" numaralı abone," +
	target +"numarasına " + amount + "adet SMSgönderildi.");
		
	}

	
	
}
