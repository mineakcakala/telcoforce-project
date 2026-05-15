package com.mine.telcoforce.patterns.observer;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct; // Spring Boot 3 kullandığın için jakarta olmalı

@Service
public class SmsNotifier implements UsageObserver {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;
    
    // 🔥 EKSİK OLAN KISIM BURASI 🔥
    // Spring Boot bu sınıfı oluşturup şifreleri çektikten hemen sonra Twilio'yu başlatır.
    @PostConstruct
    public void initTwilio() {
        Twilio.init(accountSid, authToken);
        System.out.println("✅ [TWILIO API BAŞLATILDI]");
    }

    @Override
    public void update(String phoneNumber, String eventMessage) {
        try {
            // Numarayı uluslararası formata çeviriyoruz (+90)
            String formattedNumber = "+90" + phoneNumber;

            // Twilio API'sine SMS gönderme emri
            Message sms = Message.creator(
                    new PhoneNumber(formattedNumber), // Alıcı (Kime gidecek)
                    new PhoneNumber(twilioPhoneNumber),   // Gönderen (Senin Twilio Numaran)
                    eventMessage                      // Gönderilecek Mesaj
            ).create();

            System.out.println("✅ [TWILIO SMS BAŞARIYLA GÖNDERİLDİ]");
            System.out.println("-> Tel: " + formattedNumber);
            System.out.println("-> Mesaj: " + eventMessage);
            System.out.println("-> Twilio ID: " + sms.getSid());

        } catch (Exception e) {
            System.out.println("❌ [SMS GÖNDERİM HATASI] -> " + e.getMessage());
        }
    }
}