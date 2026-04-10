package com.mine.telcoforce.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "cdr_logs")
@Getter
@Setter
public class CdrLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "calling_number", nullable = false)
    private String callingNumber; 

    @Column(name = "target_number", nullable = false)
    private String targetNumber; 

    @Column(name = "call_type", nullable = false)
    private String callType; 

    @Column(name = "amount", nullable = false)
    private int amount; 

    @Column(name = "call_time")
    private LocalDateTime callTime; 

    // Boş kurucu metotta tarihi anlık alma ayarımız olduğu için kendimiz yazıyoruz
    public CdrLog() {
        this.callTime = LocalDateTime.now();
    }

    public CdrLog(String callingNumber, String targetNumber, String callType, int amount) {
        this.callingNumber = callingNumber;
        this.targetNumber = targetNumber;
        this.callType = callType;
        this.amount = amount;
        this.callTime = LocalDateTime.now();
    }
}