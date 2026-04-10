package com.mine.telcoforce.patterns.command;

import com.mine.telcoforce.model.Line;
import com.mine.telcoforce.service.LineManagementService;

public class BlockLineCommand implements Command {
    private Line line;
    private LineManagementService lineService;

    // HATAYI ÇÖZEN CONSTRUCTOR BURASI
    public BlockLineCommand(Line line, LineManagementService lineService) {
        this.line = line;
        this.lineService = lineService;
    }

    @Override
    public void execute() {
        lineService.hattiBlokeEt(line.getPhoneNumber());
    }

    @Override
    public void undo() {
        // Bloklamanın tersi aktif etmektir
        lineService.hattiAktifEt(line.getPhoneNumber()); 
    }
}