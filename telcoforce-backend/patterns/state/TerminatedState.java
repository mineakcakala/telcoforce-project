package com.mine.telcoforce.patterns.state;

public class TerminatedState implements LineState {
    @Override
    public void makeCall(String targetNumber) {
        System.out.println("Hata: Bu hat iptal edilmiştir. İşlem yapılamaz.");
    }

    @Override
    public void useInternet(double gbAmount) {
        System.out.println("Hata: Hat iptal edildiği için ağa bağlanılamıyor.");
    }
}