package com.mine.telcoforce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Vue.js'in giriş yapabilmesi için kapıları açıyoruz
public class AuthController {

    // --- DTO (Data Transfer Object) ---
    // Vue.js'ten bize gelecek olan JSON verisini (Örn: {"username":"admin", "password":"123"})
    // Java'nın anlayabileceği bir nesneye dönüştürmek için kullandığımız ufak bir kalıp sınıf.
    public static class LoginRequest {
        public String username;
        public String password;
    }

    // --- LOGİN (GİRİŞ YAPMA) KAPISI ---
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        
        System.out.println("[GÜVENLİK KONTROLÜ] Giriş denemesi yapılıyor. Kullanıcı: " + request.username);
        
        Map<String, Object> response = new HashMap<>();

        // Şimdilik Vue.js tarafını kilitlememek için veritabanı yerine "Mock (Taklit)" bir kontrol yapıyoruz.
        // İleride buraya 'UserRepository.findByUsername()' ekleyebiliriz.
        
        // 1. Senaryo: ADMIN GİRİŞİ
        if ("admin".equals(request.username) && "1234".equals(request.password)) {
            response.put("status", "SUCCESS");
            response.put("token", "admin-gizli-anahtar-777"); // Vue.js bunu tarayıcıya (localStorage) kaydedecek
            response.put("role", "ADMIN");
            response.put("message", "Giriş Başarılı! Sisteme tam yetkiyle bağlandınız.");
            
            return ResponseEntity.ok(response); // 200 OK (Geçiş İzni Verildi)
        }
        // 2. Senaryo: STANDART KULLANICI (ABONE) GİRİŞİ
        else if ("user".equals(request.username) && "0000".equals(request.password)) {
            response.put("status", "SUCCESS");
            response.put("token", "user-gizli-anahtar-888");
            response.put("role", "USER");
            response.put("message", "Giriş Başarılı! Kendi tarifenizi görüntüleyebilirsiniz.");
            
            return ResponseEntity.ok(response); // 200 OK
        }
        // 3. Senaryo: YANLIŞ ŞİFRE VEYA KULLANICI
        else {
            response.put("status", "ERROR");
            response.put("message", "Hatalı kullanıcı adı veya şifre girdiniz!");
            
            // 401 Unauthorized (Yetkisiz Erişim) hatası fırlatıyoruz!
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response); 
        }
    }
}