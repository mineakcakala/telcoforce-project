package com.mine.telcoforce.controller;

import com.mine.telcoforce.model.Subscriber;
import com.mine.telcoforce.service.SubscriberService;
import com.mine.telcoforce.repository.SubscriberRepository;

// DECORATOR VE STRATEGY SINIFLARININ OLDUĞU PAKETİ IMPORT EDİYORUZ
import com.mine.telcoforce.patterns.decorator.*;
import com.mine.telcoforce.patterns.strategy.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subscribers") 
@CrossOrigin(origins = "*") 
public class SubscriberController {

    @Autowired
    private SubscriberService subscriberService;
    
    @Autowired
    private SubscriberRepository subscriberRepository;
    
    
 // Sınıfın en üst kısımlarında SmsNotifier'ı dahil etmeyi unutma:
    @Autowired
    private com.mine.telcoforce.patterns.observer.SmsNotifier smsNotifier;

    // VUE.JS PANELİNDEKİ BUTONLARA BASILDIĞINDA ÇALIŞACAK GERÇEK METOT
 // --- 1. KISA BUTONLAR İÇİN METOT (Askıya Al / Kısıtla) ---
    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam String newStatus) {
        try {
            System.out.println("\n--- 🚀 KISA BUTON (UPDATE-STATUS) TETİKLENDİ 🚀 ---");
            System.out.println("Gelen Yeni Statü: " + newStatus);

            Subscriber sub = subscriberRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Abone bulunamadı"));

            // Eski statüyü hafızaya al
            String eskiStatu = sub.getStatus();
            
            // Veritabanında durumu güncelle
            sub.setStatus(newStatus);
            subscriberRepository.saveAndFlush(sub);

            // Sadece statü gerçekten değiştiyse SMS at
            if (!newStatus.equals(eskiStatu)) {
                if (sub.getPhoneNumber() != null && sub.getPhoneNumber().length() >= 10) {
                    String gercekMesaj = "";
                    if ("SUSPENDED".equals(newStatus)) {
                        gercekMesaj = "Sayın " + sub.getFirstName() + ", TelcoForce hattiniz fatura borcu nedeniyle gecici olarak askiya alinmistir.";
                    } else if ("DEBT_RESTRICTED".equals(newStatus)) {
                        gercekMesaj = "Sayın " + sub.getFirstName() + ", TelcoForce hattiniz kisitlanmistir. Sadece gelen aramalari cevaplayabilirsiniz.";
                    } else if ("ACTIVE".equals(newStatus)) {
                        gercekMesaj = "Sayın " + sub.getFirstName() + ", TelcoForce hattiniz basariyla aktif edilmistir. Iyi gunler dileriz.";
                    }

                    if (!gercekMesaj.isEmpty()) {
                        System.out.println("SMS Gönderimine Başlanıyor...");
                        smsNotifier.update(sub.getPhoneNumber(), gercekMesaj);
                    }
                } else {
                    System.out.println("⚠️ İPTAL: Abonenin geçerli bir telefonu yok! (" + sub.getPhoneNumber() + ")");
                }
            } else {
                System.out.println("⚠️ İPTAL: Statü zaten " + newStatus + ", değişiklik yok, SMS atılmadı.");
            }

            return ResponseEntity.ok("Durum başarıyla güncellendi.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Hata: " + e.getMessage());
        }
    }
    
    /*// --- DECORATOR VE STRATEGY PATTERN BİRLEŞİMİ ŞOVU ---
    @PostMapping("/{id}/add-packages")
    public ResponseEntity<String> addPackages(@PathVariable Long id, @RequestBody List<String> packageCodes) {
        
        Subscriber subscriber = subscriberService.getSubscriberById(id);
        if (subscriber == null) {
            return ResponseEntity.badRequest().body("Hata: Abone bulunamadı!");
        }

        // 1. AŞAMA: DECORATOR PATTERN (Paketlerin HAM maliyetini bulalım)
        Tariff myTariff = new BaseTariff(); 
        for (String code : packageCodes) {
            if ("SPOTIFY".equals(code)) myTariff = new SpotifyAddon(myTariff);
            else if ("SOCIAL".equals(code)) myTariff = new SocialMediaAddon(myTariff);
            else if ("GAMER".equals(code)) myTariff = new GamerAddon(myTariff);
            else if ("ROAMING".equals(code)) myTariff = new InternationalRoamingAddon(myTariff);
            // Diğer paketler...
        }
        
        double rawPrice = myTariff.getCost(); // Vergisiz, indirimsiz HAM FİYAT
        String packages = myTariff.getDescription();

        // 2. AŞAMA: STRATEGY PATTERN (Abonenin tipine göre vergiyi/indirimi uygula!)
        BillingStrategy strategy;
        if ("POSTPAID".equals(subscriber.getBillingType())) {
            strategy = new PostpaidStrategy(); // Faturalı stratejisi
        } else {
            strategy = new PrepaidStrategy(); // Faturasız stratejisi
        }

        // Fiyatı stratejiye hesaplatıyoruz
        double finalPrice = strategy.calculateFinalPrice(rawPrice);
        String strategyMessage = strategy.getBillingDetails();

        // Vue.js'e hem paketleri hem de Stratejinin uyguladığı fiyatı dönüyoruz
        String responseMessage = String.format(
            "Alınan Paketler: %s\nHam Fiyat: %.2f TL\nUygulanan Strateji: %s\nÖdenecek Tutar: %.2f TL",
            packages, rawPrice, strategyMessage, finalPrice
        );

        return ResponseEntity.ok(responseMessage);
    }
    
    
    */
    
    
    
    
    

    @GetMapping("/summary/{id}")
    public ResponseEntity<?> getSubscriberSummary(@PathVariable Long id) {
        
        Subscriber subscriber = subscriberService.getSubscriberById(id);
        
        if (subscriber == null) {
            return ResponseEntity.badRequest().body("Hata: " + id + " numaralı abone bulunamadı!");
        }

        Map<String, Object> data = new HashMap<>();
        
        data.put("fullName", subscriber.getFirstName() + " " + subscriber.getLastName());
        data.put("phoneNumber", subscriber.getPhoneNumber()); 
        data.put("lineType", subscriber.getBillingType());
        data.put("status", subscriber.getStatus());
       
        // --- 🚀 İŞTE DİNAMİKLEŞTİRDİĞİMİZ KISIM 🚀 ---
        // Artık 10.0 yazmıyoruz, veritabanındaki gerçek değeri gönderiyoruz
        data.put("totalInternet", subscriber.getTotalInternet() != null ? subscriber.getTotalInternet() : 10.0);
        data.put("remainingInternet", subscriber.getRemainingInternet() != null ? subscriber.getRemainingInternet() : 10.0);
        // --------------------------------------------

        data.put("tariffName", "TelcoForce Pro Tarife");
        data.put("totalMinutes", 1000);
        data.put("remainingMinutes", 1000);
        data.put("totalSms", 1000);
        data.put("remainingSms", 1000);

        return ResponseEntity.ok(data);
    }

    @PostMapping
    public Subscriber addSubscriber(@RequestBody Subscriber subscriber) {
        return subscriberService.createSubscriber(subscriber);
    }
    
    @GetMapping
    public List<Subscriber> getSubscribers() {
        return subscriberService.getAllSubscribers();
    }
    
    // ---------------------------------------------------------
    // --- 1. AHMET'İ YARATMA KAPISI (FATURASIZ STRATEJİ) ---
    // ---------------------------------------------------------
    @GetMapping("/createDummy")
    public String createDummy() {
        Subscriber s = new Subscriber();
        s.setTcNo("11223344556"); 
        s.setFirstName("Ahmet"); 
        s.setLastName("Yılmaz");
        s.setEmail("ahmet@telcoforce.com"); 
        s.setStatus("ACTIVE"); 
        s.setBillingType("PREPAID"); // <--- AHMET FATURASIZ
        subscriberService.createSubscriber(s);
        return "Tebrikler! Gerçek veritabanına Ahmet eklendi. Abone ID: " + s.getId();
    }
    
    // ---------------------------------------------------------
    // --- 2. MEHMET'İ YARATMA KAPISI (FATURALI STRATEJİ) ---
    // ---------------------------------------------------------
    @GetMapping("/createPostpaidDummy")
    public String createPostpaidDummy() {
        Subscriber s = new Subscriber();
        s.setTcNo("10203040506"); // <--- TC'Yİ DEĞİŞTİRDİK
        s.setFirstName("Mehmet"); 
        s.setLastName("Demir");
        s.setEmail("mehmet.yepyeni@telcoforce.com"); // <--- E-POSTAYI DEĞİŞTİRDİK
        s.setStatus("ACTIVE"); 
        s.setBillingType("POSTPAID"); 
        subscriberService.createSubscriber(s);
        return "Tebrikler! Gerçek veritabanına Mehmet eklendi. Abone ID: " + s.getId();
    }
    
 // --- 2. ANA DÜZENLEME MODALI İÇİN METOT (Ad, Soyad, Statü vb.) ---
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSubscriber(@PathVariable Long id, @RequestBody Subscriber updatedData) {
        try {
            System.out.println("\n--- 📝 DETAYLI GÜNCELLEME İSTEĞİ GELDİ ---");
            
            Subscriber existingSubscriber = subscriberRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Abone bulunamadı!"));

            // ESKİ STATÜYÜ HAFIZAYA ALIYORUZ (Karşılaştırmak için)
            String eskiStatu = existingSubscriber.getStatus();

            // Verileri ezme işlemleri
            existingSubscriber.setFirstName(updatedData.getFirstName());
            existingSubscriber.setLastName(updatedData.getLastName());
            
            if (updatedData.getEmail() != null) existingSubscriber.setEmail(updatedData.getEmail());
            
            if (updatedData.getTcNo() != null) {
                existingSubscriber.setTcNo(updatedData.getTcNo().replaceAll("\\s+", ""));
            }
            
            if (updatedData.getPhoneNumber() != null) {
                String temizTelefon = updatedData.getPhoneNumber().replaceAll("[^0-9]", "");
                if (temizTelefon.length() == 11 && temizTelefon.startsWith("0")) {
                    temizTelefon = temizTelefon.substring(1);
                }
                existingSubscriber.setPhoneNumber(temizTelefon);
            }
            
            if (updatedData.getStatus() != null) existingSubscriber.setStatus(updatedData.getStatus());
            if (updatedData.getBillingType() != null) existingSubscriber.setBillingType(updatedData.getBillingType());

            // Kaydet ve ANINDA Veritabanına İşle (Zorla!)
            subscriberRepository.saveAndFlush(existingSubscriber);

            // --- 🚀 OBSERVER PATTERN: SADECE STATÜ DEĞİŞTİYSE SMS AT 🚀 ---
            String yeniStatu = existingSubscriber.getStatus();
            
            if (yeniStatu != null && !yeniStatu.equals(eskiStatu)) {
                 System.out.println("✅ Statü Değişimi Algılandı: " + eskiStatu + " -> " + yeniStatu);
                 
                 if (existingSubscriber.getPhoneNumber() != null && existingSubscriber.getPhoneNumber().length() >= 10) {
                     String gercekMesaj = "";
                     if ("SUSPENDED".equals(yeniStatu)) {
                         gercekMesaj = "Sayın " + existingSubscriber.getFirstName() + ", TelcoForce hattiniz gecici olarak askiya alinmistir.";
                     } else if ("DEBT_RESTRICTED".equals(yeniStatu)) {
                         gercekMesaj = "Sayın " + existingSubscriber.getFirstName() + ", TelcoForce hattiniz kisitlanmistir.";
                     } else if ("ACTIVE".equals(yeniStatu)) {
                         gercekMesaj = "Sayın " + existingSubscriber.getFirstName() + ", TelcoForce hattiniz basariyla aktif edilmistir.";
                     }

                     if (!gercekMesaj.isEmpty()) {
                         smsNotifier.update(existingSubscriber.getPhoneNumber(), gercekMesaj);
                     }
                 } else {
                     System.out.println("⚠️ SMS İptal: Numarası geçersiz veya yok.");
                 }
            } else {
                 System.out.println("ℹ️ Statü değişmedi (" + eskiStatu + "). Sadece bilgi güncellemesi yapıldı, SMS atılmadı.");
            }
            
            return ResponseEntity.ok("Abone başarıyla güncellendi.");
            
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.badRequest().body("Güncelleme hatası: " + e.getMessage());
        }
    }
    
 // --- 1. YENİ ABONE EKLEME (CREATE) ---
    @PostMapping("/create")
    public ResponseEntity<?> createSubscriber(@RequestBody Subscriber newSubscriber) {
        try {
            // Telefon numarasını veritabanına girmeden önce temizle (Hata almamak için)
            if (newSubscriber.getPhoneNumber() != null) {
                String temizTelefon = newSubscriber.getPhoneNumber().replaceAll("[^0-9]", "");
                if (temizTelefon.length() == 11 && temizTelefon.startsWith("0")) {
                    temizTelefon = temizTelefon.substring(1);
                }
                newSubscriber.setPhoneNumber(temizTelefon);
            }
            
            // TC Numarasındaki boşlukları temizle
            if (newSubscriber.getTcNo() != null) {
                newSubscriber.setTcNo(newSubscriber.getTcNo().replaceAll("\\s+", ""));
            }

            // Varsayılan olarak hesabı AKTİF yap
            if (newSubscriber.getStatus() == null) {
                newSubscriber.setStatus("ACTIVE");
            }

            subscriberRepository.save(newSubscriber);
            return ResponseEntity.ok("Yeni abone başarıyla eklendi.");
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Ekleme hatası: " + e.getMessage());
        }
    }

    // --- 2. ABONE SİLME (DELETE) ---
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSubscriber(@PathVariable Long id) {
        try {
            subscriberRepository.deleteById(id);
            return ResponseEntity.ok("Abone başarıyla silindi.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Silme hatası: " + e.getMessage());
        }
    }
    
    
    
    

    @PutMapping("/use-data/{id}")
    public ResponseEntity<?> useData(@PathVariable Long id, @RequestParam double usedGB) {
        
        Subscriber sub = subscriberRepository.findById(id).orElseThrow(() -> new RuntimeException("Abone bulunamadı"));
                
        try {
        	 
        	sub.getLineState().useInternet(usedGB);
        	
            double total = (sub.getTotalInternet() != null) ? sub.getTotalInternet() : 10.0;
            double eski = (sub.getRemainingInternet() != null) ? sub.getRemainingInternet() : 10.0;
            double yeni = eski - usedGB;
            if (yeni < 0) yeni = 0;

            System.out.println("\n--- 🔍 KOTA TAKİP LOGU ---");
            System.out.println("Abone: " + sub.getFirstName());
            System.out.println("Eski Kalan: " + eski + " GB");
            System.out.println("Kullanılan: " + usedGB + " GB");
            System.out.println("Yeni Kalan: " + yeni + " GB");
            System.out.println("Hesaplanan %20 Sınırı: " + (total * 0.20) + " GB");

            sub.setRemainingInternet(yeni);
            subscriberRepository.save(sub);

            // --- SMS TETİKLEME KONTROLÜ ---
            if (sub.getPhoneNumber() != null && sub.getPhoneNumber().length() >= 10) {
                
                double sinir20 = total * 0.20;

                // DURUM 1: %80 Kullanım (Yani %20 Kalan)
                if (eski > sinir20 && yeni <= sinir20) {
                    System.out.println("🚀 SMS TETİKLENDİ: %80 Sınırı Geçildi!");
                    smsNotifier.update(sub.getPhoneNumber(), "TelcoForce: Internet kotanizin %80'ini kullandiniz.");
                } 
                // DURUM 2: %100 Kullanım (Bitiş)
                else if (eski > 0 && yeni == 0) {
                    System.out.println("🚀 SMS TETİKLENDİ: Kota Tamamen Bitti!");
                    smsNotifier.update(sub.getPhoneNumber(), "TelcoForce: Internet kotaniz bitmistir.");
                } else {
                    System.out.println("ℹ️ SMS Tetiklenmedi: Şartlar sağlanmadı (Ya zaten sınırdasın ya da henüz gelmedin).");
                }
            }
            
           
            return ResponseEntity.ok("Kullanım başarılı. Yeni kota: " + sub.getRemainingInternet());
       
			
		} catch (Exception e) {
			// Eğer SuspendedState'e takılırsa, Vue.js'e 400 Bad Request ve uyarı mesajı döner
            return ResponseEntity.badRequest().body(e.getMessage());
		}
    
    
    
    }
    
    
    
    
    
    
    @PostMapping("/{id}/add-packages")
    public ResponseEntity<String> addPackages(@PathVariable Long id, @RequestBody List<String> packageCodes) {
        
        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Abone bulunamadı!"));

        // 1. AŞAMA: DECORATOR PATTERN (Fiyat hesaplama - Mevcut kodun)
        Tariff myTariff = new BaseTariff(); 
        double eklenenGb = 0.0; // Paketten gelecek interneti burada toplayacağız

        for (String code : packageCodes) {
            if ("SPOTIFY".equals(code)) {
                myTariff = new SpotifyAddon(myTariff);
                eklenenGb += 1.0; // Spotify paketi 1GB versin
            } else if ("SOCIAL".equals(code)) {
                myTariff = new SocialMediaAddon(myTariff);
                eklenenGb += 5.0; // Sosyal Medya paketi 5GB versin
            } else if ("GAMER".equals(code)) {
                myTariff = new GamerAddon(myTariff);
                eklenenGb += 10.0; // Gamer paketi 10GB versin
            } else if ("ROAMING".equals(code)) {
                myTariff = new InternationalRoamingAddon(myTariff);
                // Roaming internet vermeyebilir, sadece yurt dışı izni
            }
        }
        
        double rawPrice = myTariff.getCost();

        // 2. AŞAMA: VERİTABANI GÜNCELLEME (İşte sihirli dokunuş!)
        // Mevcut kotasına yeni GB'ları ekliyoruz
        double eskiToplam = subscriber.getTotalInternet() != null ? subscriber.getTotalInternet() : 10.0;
        double eskiKalan = subscriber.getRemainingInternet() != null ? subscriber.getRemainingInternet() : 10.0;

        subscriber.setTotalInternet(eskiToplam + eklenenGb);
        subscriber.setRemainingInternet(eskiKalan + eklenenGb);

        // Değişiklikleri MySQL'e kalıcı olarak yazıyoruz
        subscriberRepository.save(subscriber);

        // 3. AŞAMA: STRATEGY PATTERN (Fatura hesaplama - Mevcut kodun)
        BillingStrategy strategy = "POSTPAID".equals(subscriber.getBillingType()) 
                                   ? new PostpaidStrategy() : new PrepaidStrategy();
        double finalPrice = strategy.calculateFinalPrice(rawPrice);

        String responseMessage = String.format(
            "Paketler Başarıyla Tanımlandı!\nEklenen İnternet: %.2f GB\nYeni Toplam Kotanız: %.2f GB\nÖdenen Tutar: %.2f TL",
            eklenenGb, subscriber.getTotalInternet(), finalPrice
        );

        return ResponseEntity.ok(responseMessage);
    }
 
  
}