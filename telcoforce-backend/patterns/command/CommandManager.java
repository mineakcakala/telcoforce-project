package com.mine.telcoforce.patterns.command;

import org.springframework.stereotype.Service;
import java.util.Stack;

@Service // Spring bu sınıfı hafızada tek (Singleton) olarak tutar
public class CommandManager {

    // Yapılan işlemleri üst üste dizeceğimiz hafıza (Yığın)
    private final Stack<Command> commandHistory = new Stack<>();

    // Yeni bir işlem geldiğinde çalıştır ve hafızaya at
    public void executeCommand(Command command) {
        command.execute();
        commandHistory.push(command);
    }

    // Geri al (Undo) butonuna basıldığında çalışacak metod
    public boolean undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop(); // Son işlemi yığından al
            lastCommand.undo(); // İşlemi tersine çevir
            return true;
        }
        return false; // Geri alınacak işlem yoksa false dön
    }
}