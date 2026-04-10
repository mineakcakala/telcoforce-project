package com.mine.telcoforce.patterns.proxy;

// Gerçek kasaya giden yolu tutan Güvenlik Görevlisi (Proxy)

public class CdrAccessProxy implements CdrService {

    private RealCdrService realCdrService; // Asıl nesneyi gizlice içinde tutar
    private String userRole;               // İsteği yapanın yetkisi

    public CdrAccessProxy(String userRole) {
        this.userRole = userRole;
    }

    @Override
    public void getCdrDetails(String phoneNumber) {
        // GÜVENLİK KONTROLÜ
        if ("ADMIN".equalsIgnoreCase(userRole)) {
            System.out.println("[PROXY] Güvenlik Taraması Başarılı. Yetki: ADMIN. Kasaya erişim izni veriliyor.");
            
            // Gerçek nesneyi sadece ihtiyaç anında ve yetki varsa üretiriz (Lazy Initialization)
            if (realCdrService == null) {
                realCdrService = new RealCdrService();
            }
            // Yetki tamamsa gerçek nesnenin metodunu tetikle
            realCdrService.getCdrDetails(phoneNumber);
            
        } else {
            // Yetkisi yoksa anında kapıdan kov!
            System.err.println("[PROXY - ERİŞİM REDDEDİLDİ] Güvenlik İhlali! Yetki: '" + userRole + "'. Sadece ADMIN'ler CDR verilerini görebilir!");
        }
    }
}