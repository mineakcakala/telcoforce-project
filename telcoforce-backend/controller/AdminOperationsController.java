package com.mine.telcoforce.controller;

import com.mine.telcoforce.model.Line;
import com.mine.telcoforce.model.Subscriber;
import com.mine.telcoforce.patterns.command.ActivateLineCommand;
import com.mine.telcoforce.patterns.command.BlockLineCommand;
import com.mine.telcoforce.patterns.command.Command;
import com.mine.telcoforce.patterns.command.CommandManager;
import com.mine.telcoforce.patterns.command.UpdateStatusCommand;
import com.mine.telcoforce.repository.LineRepository;
import com.mine.telcoforce.repository.SubscriberRepository;
import com.mine.telcoforce.service.LineManagementService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController 
@RequestMapping("/api/admin/lines") 
@CrossOrigin(origins = "*") 
public class AdminOperationsController {
    
    @Autowired
    private CommandManager commandManager; // Yöneticimizi çağırıyoruz

    @Autowired
    private LineManagementService lineService;

    @Autowired
    private LineRepository lineRepository; 

    @Autowired
    private SubscriberRepository subscriberRepository;

    // 1. TÜM ABONELERİ GETİR
    @GetMapping("/subscribers")
    public List<Subscriber> getAllSubscribers() {
        System.out.println("DEBUG: Admin panel için aboneler çekiliyor...");
        return subscriberRepository.findAll();
    }

    // 2. TÜM HATLARI GETİR
    @GetMapping("/all")
    public List<Line> getAllLines() {
        return lineRepository.findAll(); 
    }

    // 3. HATTI BLOKE ET (CommandManager Üzerinden)
    @PutMapping("/block/{phoneNumber}")
    public ResponseEntity<String> blockLine(@PathVariable String phoneNumber) {
        Line line = lineRepository.findByPhoneNumber(phoneNumber);
        if (line == null) {
            return ResponseEntity.status(404).body("[HATA] " + phoneNumber + " numaralı hat bulunamadı.");
        }

        // Komutu oluştur ve Manager'a ver (Çalıştırır ve hafızaya atar)
        Command blockCommand = new BlockLineCommand(line, lineService);
        commandManager.executeCommand(blockCommand);
        
        return ResponseEntity.ok(phoneNumber + " numaralı hat başarıyla BLOKE edildi.");
    }

    // 4. HATTI AKTİF ET (CommandManager Üzerinden)
    @PutMapping("/activate/{phoneNumber}")
    public ResponseEntity<String> activateLine(@PathVariable String phoneNumber) {
        Line line = lineRepository.findByPhoneNumber(phoneNumber);
        if (line == null) {
            return ResponseEntity.status(404).body("[HATA] " + phoneNumber + " numaralı hat bulunamadı.");
        }

        // Komutu oluştur ve Manager'a ver
        Command activateCommand = new ActivateLineCommand(line, lineService);
        commandManager.executeCommand(activateCommand);

        return ResponseEntity.ok(phoneNumber + " numaralı hat başarıyla AKTİF edildi.");
    }
    
    // 5. ABONE DURUMUNU GÜNCELLE (State Pattern Tetikleyicisi + CommandManager)
    @PutMapping("/update-status/{id}")
    public ResponseEntity<String> updateSubscriberStatus(@PathVariable Long id, @RequestParam String newStatus) {
        
        Optional<Subscriber> subOpt = subscriberRepository.findById(id);
        
        if (!subOpt.isPresent()) {
            return ResponseEntity.status(404).body("[HATA] Abone bulunamadı.");
        }

        Subscriber subscriber = subOpt.get();
        
        // 🔥 Doğrudan kaydetmek yerine UpdateStatusCommand kullanıyoruz 🔥
        Command updateCommand = new UpdateStatusCommand(subscriber, newStatus, subscriberRepository);
        commandManager.executeCommand(updateCommand);
        
        return ResponseEntity.ok("Abone durumu başarıyla " + newStatus + " yapıldı.");
    }

    // 6. 🚀 GERİ AL (UNDO) İŞLEMİ 🚀
    @PostMapping("/undo")
    public ResponseEntity<String> undoLastAction() {
        boolean success = commandManager.undoLastCommand();
        
        if (success) {
            return ResponseEntity.ok("Son işlem başarıyla geri alındı!");
        } else {
            return ResponseEntity.badRequest().body("Geri alınacak bir işlem bulunamadı.");
        }
    }
}