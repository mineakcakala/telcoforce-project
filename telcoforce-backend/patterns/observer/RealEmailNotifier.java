package com.mine.telcoforce.patterns.observer;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;


//bu bizim yeni dinleyicimiz(Observer).Sisteme eklendiğinde gerçek mail atar!
public class RealEmailNotifier implements UsageObserver {

	private JavaMailSender mailSender;
	private String targetEmail;
	
	
	//Constructor: Bu sınıfı yaratırken Spring'in kuryesini ve kime mail atacağını veriyoruz
	public RealEmailNotifier (JavaMailSender mailSender, String targetEmail) {
		this.mailSender=mailSender;
		this.targetEmail=targetEmail;
	}
	
	
	
	
	
	@Override
	public void update(String phoneNumber, String eventMessage) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(targetEmail);
			message.setSubject("TelcoForce: Kota Uyarı Bildirimi");
			message.setText("Sayın" + phoneNumber +"numaralı abonemiz,/n/n" +
			eventMessage + "/n/n Bizi tercih ettiğiniz için teşekkürler.");
			
			mailSender.send(message);//kurye yola çıktı
			System.out.println("[GERÇEK E-POSTA GÖNDERİLDİ] ->" + targetEmail);
			
			
			
		}catch (Exception e) {
			System.out.println("[E-POSTA HATASI] Gönderilemedi:" + e.getMessage());
		}
	}
	
	

}
