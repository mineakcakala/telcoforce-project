package com.mine.telcoforce.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.mine.telcoforce.patterns.state.ActiveState;
import com.mine.telcoforce.patterns.state.LineState;
import com.mine.telcoforce.patterns.state.SuspendedState;


@Entity
@Table(name = "phone_lines")
@Getter
@Setter
@NoArgsConstructor // JPA'nın zorunlu kıldığı boş kurucu metodu otomatik yazar
public class Line {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "phone_number", unique = true, nullable = false, length = 15)
    private String phoneNumber; 


    

    
    
    
    
    
    
    
    
    @Column(name = "status")
    private String status; // Veritabanındaki AKTIF / ASKIDA yazısı

    // 🔥 İŞTE STATE PATTERN KÖPRÜSÜ 🔥
    // @Transient: Bu veritabanında bir sütun değil, çalışma zamanında (RAM'de) üretilecek demek.
    @Transient
    public LineState getLineState() {
        if ("ASKIDA".equals(this.status)) {
            return new SuspendedState();
        } else if ("KAPALI".equals(this.status)) {
            // İleride BarredState eklersen buraya koyarsın
            return new SuspendedState(); // Şimdilik kapalıyı da askıda gibi düşünelim
        }
        // Varsayılan olarak her zaman AKTIF kabul et
        return new ActiveState();
    }
    
    
    
}