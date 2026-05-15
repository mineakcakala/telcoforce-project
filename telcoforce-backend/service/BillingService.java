package com.mine.telcoforce.service;

import com.mine.telcoforce.model.CdrLog;
import com.mine.telcoforce.patterns.factory.CdrFactory;
import com.mine.telcoforce.repository.CdrLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service // Spring Boot'a bu sınıfın bir İş Mantığı Servisi olduğunu söyler
public class BillingService {

    @Autowired // Garsonu (Repository) otomatik olarak bu sınıfa bağla
    private CdrLogRepository cdrRepository;

    // --- BÜYÜK BİRLEŞİM: Factory Pattern -> Entity -> MySQL ---
    public String kayitOlusturVeKaydet(String callingNumber, String targetNumber, String callType, int amount) {
        
        System.out.println("\n[SİSTEM] " + callingNumber + " için " + callType + " isteği alındı...");

        // 1. ADIM: Efsanevi Fabrikamızdan (Factory Pattern) kalıp nesnemizi istiyoruz!
        // Dikkat et, burada CdrFactory bize sadece console'a yazı yazan bir arayüz dönüyordu.
        com.mine.telcoforce.patterns.factory.Cdr factoryUrunu = CdrFactory.createCdr(callType);
        
        if (factoryUrunu != null) {
            // Fabrikanın sanal işlemini çalıştır (Console Şovu)
            factoryUrunu.generateRecord(callingNumber, targetNumber, amount);
        }

        // 2. ADIM: Sanal fabrikadaki işlemi GERÇEK veritabanı nesnesine (Entity) dönüştürüyoruz
        CdrLog yeniKayit = new CdrLog(callingNumber, targetNumber, callType, amount);

        // 3. ADIM: Garsona (Repository) "Bu nesneyi MySQL'e kaydet!" emrini veriyoruz
        cdrRepository.save(yeniKayit);

        String sonuc = "[BAŞARILI] Arama kaydı (CDR) başarıyla MySQL veritabanına kaydedildi!";
        System.out.println(sonuc);
        return sonuc;
    }
}