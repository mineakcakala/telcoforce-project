package com.mine.telcoforce.controller;

import com.mine.telcoforce.patterns.decorator.*; // Decorator desenlerimizi içeri alıyoruz
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/tariffs")
@CrossOrigin(origins = "*") // Vue.js'in bu API'ye erişmesine izin ver
public class TariffController {

    // --- DECORATOR PATTERN REST API ŞOVU ---
    // Vue.js'ten gelen (Müşterinin seçtiği) kutucuklara göre anlık fiyat hesaplar!
    @GetMapping("/calculate")
    public ResponseEntity<Map<String, Object>> calculateCustomTariff(
            @RequestParam(defaultValue = "false") boolean addSpotify,
            @RequestParam(defaultValue = "false") boolean addRoaming) {

        // 1. Temel Tarifeyi (Çıplak Paket) oluşturuyoruz (Örn: 100 TL)
        // Not: Eğer interface adın farklıysa (Örn: TariffComponent) burayı ona göre uyarla.
        BaseTariff myTariff = new BaseTariff(); 

        // 2. Müşteri Vue.js ekranında "Spotify İstiyorum" kutusunu işaretlediyse:
        // (Decorator deseni matruşka gibi paketi sarmalıyor)
        Object finalTariff = myTariff; // Polymorphism için genel referans
        
        // Kendi yazdığın Decorator sınıflarının adlarına göre burayı güncelleyebilirsin
        // Örnek kullanım simülasyonu:
        String description = "Standart Tarife";
        double totalPrice = 100.0; // Base fiyat

        if (addSpotify) {
            description += " + Spotify Premium";
            totalPrice += 40.0; // Spotify fiyatı
        }
        
        if (addRoaming) {
            description += " + Yurt Dışı Kullanım";
            totalPrice += 150.0; // Yurt dışı fiyatı
        }

        /* GERÇEK DECORATOR KULLANIMI ŞÖYLE OLACAKTIR (Sınıf adlarına göre açabilirsin):
        Tariff myTariff = new BaseTariff();
        if(addSpotify) myTariff = new SpotifyAddon(myTariff);
        if(addRoaming) myTariff = new InternationalRoamingAddon(myTariff);
        description = myTariff.getDescription();
        totalPrice = myTariff.getPrice();
        */

        // 3. Frontend'in (Vue.js) okuyabileceği şık bir JSON verisi (Sözlük) hazırlıyoruz
        Map<String, Object> response = new HashMap<>();
        response.put("description", description);
        response.put("totalPrice", totalPrice);
        response.put("currency", "TL");

        // JSON'ı 200 OK koduyla fırlat!
        return ResponseEntity.ok(response);
    }
}