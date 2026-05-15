package com.mine.telcoforce.repository;

import com.mine.telcoforce.model.Line;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LineRepository extends JpaRepository<Line, Long> {
    
    // Spring Boot'un Sihri: Sadece metodun adını İngilizce kurallarına göre yazıyoruz.
    // O arka planda "SELECT * FROM lines WHERE phone_number = ?" SQL kodunu kendi yazıyor!
	Line findByPhoneNumber(String phoneNumber);
}