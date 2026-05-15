package com.mine.telcoforce.patterns.command;

import com.mine.telcoforce.model.Line;
import com.mine.telcoforce.service.LineManagementService;

public class ActivateLineCommand implements Command {
    private Line line;
    private LineManagementService lineService;

    // HATAYI ÇÖZEN CONSTRUCTOR BURASI
    public ActivateLineCommand(Line line, LineManagementService lineService) {
        this.line = line;
        this.lineService = lineService;
    }

    @Override
    public void execute() {
        lineService.hattiAktifEt(line.getPhoneNumber());
    }

    @Override
    public void undo() {
        // Aktif etmenin tersi bloke etmektir
        lineService.hattiBlokeEt(line.getPhoneNumber()); 
    }
}