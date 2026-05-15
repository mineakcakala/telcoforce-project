package com.mine.telcoforce.patterns.state;

public class ActiveState implements LineState {
	@Override
    public void useInternet(double gbAmount) {
        // Aktif olduğu için hiçbir şey yapmıyoruz (hata fırlatmıyoruz),
        // İşlemin devam etmesine izin veriyoruz.
        System.out.println("State Check: Hat aktif, " + gbAmount + " GB kullanıma izin verildi.");
    }

    @Override
    public void makeCall(String targetNumber) {
        System.out.println("State Check: Hat aktif, aramaya izin verildi.");
    }
}