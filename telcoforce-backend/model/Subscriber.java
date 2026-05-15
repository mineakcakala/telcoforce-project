package com.mine.telcoforce.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore; // Bu import çok önemli!

@Entity
@Table(name ="subscribers")
@Data
public class Subscriber {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false, length = 11)
	private String tcNo;

	@Column(nullable = false, length = 50)
	private String firstName;
	
	@Column(nullable = false, length = 50)
	private String lastName;
	
	@Column(unique = true, length = 100)
    private String email;
	
	@Column(length = 10)
	private String phoneNumber;
	
	private LocalDateTime createdAt;
	
	@Column(nullable = false)
	private String status = "ACTIVE"; 
	
	@Column(nullable = false)
	private String billingType = "POSTPAID"; 
	
	
	// Subscriber.java içine ekle
	@Column(nullable = false)
	private Double totalInternet = 10.0; // Varsayılan 10 GB

	@Column(nullable = false)
	private Double remainingInternet = 10.0; // Başlangıçta 10 GB kalsın

    // VUE.JS İÇİN EK ALANLAR (Veritabanına kaydedilmez, sadece JSON'da görünür)
    @Transient
    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    @Transient
    public String getTariffName() {
        return "TelcoForce Pro Tarife"; // Şimdilik statik, ileride tarifeye bağlarsın
    }

    
 
    
    
	// --- PATTERN NESNELERİ (JSON'da Hata Veren Kısımlar) ---
    
	@Transient
    @JsonIgnore // Hatanın çözümü burası! JSON'a dönüştürülmesini engeller.
	private com.mine.telcoforce.patterns.state.LineState lineState;
	
	@Transient
    @JsonIgnore // Strateji nesnesini de JSON dışı bırakıyoruz.
	private com.mine.telcoforce.patterns.strategy.BillingStrategy billingStrategy;
	
	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
	}
	
	// STATE PATTERN (Hata vermemesi için @JsonIgnore ekliyoruz)
    @JsonIgnore
	public com.mine.telcoforce.patterns.state.LineState getLineState() {
		if ("ACTIVE".equals(this.status)) {
			return new com.mine.telcoforce.patterns.state.ActiveState();
		} else if ("SUSPENDED".equals(this.status)) {
			return new com.mine.telcoforce.patterns.state.SuspendedState();
		} else {
			return new com.mine.telcoforce.patterns.state.TerminatedState();
		}
	}
	
	// STRATEGY PATTERN (Hata vermemesi için @JsonIgnore ekliyoruz)
    @JsonIgnore
	public com.mine.telcoforce.patterns.strategy.BillingStrategy getBillingStrategy(){
		if("PREPAID".equals(this.billingType)) {
			return new com.mine.telcoforce.patterns.strategy.PrepaidStrategy(); 
		} else {
			return new com.mine.telcoforce.patterns.strategy.PostpaidStrategy();
		}
	}
}