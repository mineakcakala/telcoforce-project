package com.mine.telcoforce.patterns.state;

public class SuspendedState implements LineState {
	@Override
    public void useInternet(double gbAmount) {
        // Abone askıdayken internet kullanmaya çalışırsa sistemi durdur!
        throw new IllegalStateException("Hattınız askıdadır (Kısıtlı). İnternet kullanımı yapamazsınız!");
    }

    @Override
    public void makeCall(String targetNumber) {
        // Askıdaki hat sadece aranabilir, dışarıyı arayamaz.
        throw new IllegalStateException("Hattınız giden aramalara kapalıdır. Sadece çağrı alabilirsiniz.");
    }
}