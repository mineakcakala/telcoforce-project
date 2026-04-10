package com.mine.telcoforce.patterns.command;

public interface Command {
	void execute();//komutu çalıştır
	void undo();//yanlışlık olursa işlemi geri al
	

}
