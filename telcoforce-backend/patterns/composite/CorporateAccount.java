package com.mine.telcoforce.patterns.composite;

import java.util.ArrayList;
import java.util.List;

// Ana dal (Composite) sınıfımız. İçinde 'AccountComponent' tipinde alt elemanlar tutar.
public class CorporateAccount implements AccountComponent {
    
    private String companyName;
    // Bireysel hat da tutabilir, başka bir CorporateAccount (Alt departman) da tutabilir!
    private List<AccountComponent> childAccounts = new ArrayList<>();

    public CorporateAccount(String companyName) {
        this.companyName = companyName;
    }

    // Alt hiyerarşiye eleman ekleme
    public void addAccount(AccountComponent account) {
        childAccounts.add(account);
    }

    @Override
    public void showAccountDetails() {
        System.out.println("\n[KORPORATİF HESAP] --- " + companyName + " ---");
        // Kendi içindeki tüm alt hesaplara (bireysel veya departman) "kendini göster" der
        for (AccountComponent account : childAccounts) {
            account.showAccountDetails();
        }
    }

    @Override
    public double calculateTotalBill() {
        double total = 0;
        // İçindeki TÜM elemanların borcunu rekürsif olarak toplar
        for (AccountComponent account : childAccounts) {
            total += account.calculateTotalBill();
        }
        return total;
    }
}