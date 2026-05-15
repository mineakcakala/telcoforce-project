package com.mine.telcoforce.patterns.factory;

public class VoiceCdr implements Cdr {
    @Override
    public void generateRecord(String phoneNumber, String target, int amount) {
        System.out.println("[CDR FABRİKASI - SES] " + phoneNumber + " numaralı abone, " + 
                           target + " numarasını " + amount + " dakika aradı.");
    }
}