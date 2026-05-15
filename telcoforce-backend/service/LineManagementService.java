package com.mine.telcoforce.service;

import com.mine.telcoforce.model.Line;
import com.mine.telcoforce.patterns.command.ActivateLineCommand;
import com.mine.telcoforce.patterns.command.BlockLineCommand;
import com.mine.telcoforce.patterns.command.Command;
import com.mine.telcoforce.repository.LineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service // Spring Boot'a bunun bir servis olduğunu söylüyoruz
public class LineManagementService {
	
	

    @Autowired
    private LineRepository lineRepository; // MySQL ile konuşan garsonumuz
 // 1. YENİ HAT OLUŞTURMA (Varsayılan State: ACTIVE)
    public String yeniHatOlustur(String phoneNumber) {
        // Önce MySQL'e soruyoruz: Bu numara zaten var mı? (Optional yerine direkt nesneyi alıyoruz)
        Line mevcutHat = lineRepository.findByPhoneNumber(phoneNumber);
        
        // Eğer veritabanından dönen nesne null değilse, bu numara zaten var demektir
        if (mevcutHat != null) {
            return "[HATA] " + phoneNumber + " numarası zaten sistemde kayıtlı!";
        }

     
     // Yoksa yeni hat olustur ve durumunu AKTİF yap
        Line yeniHat = new Line();           // 1. Boş nesne üret
        yeniHat.setPhoneNumber(phoneNumber); // 2. Numarayı ata
        yeniHat.setStatus("ACTIVE");         // 3. Durumu ata
        lineRepository.save(yeniHat);        // 4. Veritabanına kaydet
      
        
        return "[BAŞARILI] " + phoneNumber + " numaralı yeni hat veritabanına eklendi (Durum: ACTIVE).";
    }

 // 2. HATTI BLOKE ET (Service katmanı sadece iş mantığını ve DB kaydını yapar)
    public String hattiBlokeEt(String phoneNumber) {
        Line hat = lineRepository.findByPhoneNumber(phoneNumber);

        if (hat == null) {
            return "[HATA] Sistemde " + phoneNumber + " numaralı bir hat bulunamadı!";
        }

        // MySQL'i Güncelle (Durumu SUSPENDED - Borçlu/Askıya alınmış yapıyoruz)
        hat.setStatus("SUSPENDED");
        lineRepository.save(hat); // JPA, ID'si olan nesneyi save yaparsan INSERT değil UPDATE yapar!

        return "[BAŞARILI] " + phoneNumber + " numaralı hattın durumu MySQL'de 'SUSPENDED' olarak GÜNCELLENDİ.";
    }
 // 3. HATTI TEKRAR AKTİF ETME (Service katmanı sadece iş mantığını ve DB kaydını yapar)
    public String hattiAktifEt(String phoneNumber) {
        Line hat = lineRepository.findByPhoneNumber(phoneNumber);

        if (hat == null) {
            return "[HATA] Sistemde " + phoneNumber + " numaralı bir hat bulunamadı!";
        }

        // MySQL'i Güncelle
        hat.setStatus("ACTIVE");
        lineRepository.save(hat);

        return "[BAŞARILI] " + phoneNumber + " numaralı hattın durumu MySQL'de 'ACTIVE' olarak GÜNCELLENDİ.";
    }
}