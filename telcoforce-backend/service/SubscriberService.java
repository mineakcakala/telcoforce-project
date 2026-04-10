package com.mine.telcoforce.service;

import com.mine.telcoforce.model.Subscriber;
import com.mine.telcoforce.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberService {

    @Autowired
    private SubscriberRepository subscriberRepository;

    // Yeni abone kaydetme veya var olanı güncelleme
    public Subscriber createSubscriber(Subscriber subscriber) {
        return subscriberRepository.save(subscriber);
    }

    // Veritabanındaki tüm aboneleri liste halinde getirme
    public List<Subscriber> getAllSubscribers() {
        return subscriberRepository.findAll();
    }

    // ID numarasına göre tek bir aboneyi bulup getirme
    public Subscriber getSubscriberById(Long id) {
        // Eğer o ID'de bir abone yoksa null (boş) döndürür
        return subscriberRepository.findById(id).orElse(null);
    }
}