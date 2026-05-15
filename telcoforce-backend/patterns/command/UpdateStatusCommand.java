package com.mine.telcoforce.patterns.command;
import com.mine.telcoforce.model.Subscriber;
import com.mine.telcoforce.repository.SubscriberRepository;

public class UpdateStatusCommand implements Command {
    private Subscriber subscriber;
    private String oldStatus;
    private String newStatus;
    private SubscriberRepository repository;

    public UpdateStatusCommand(Subscriber subscriber, String newStatus, SubscriberRepository repository) {
        this.subscriber = subscriber;
        this.newStatus = newStatus;
        this.oldStatus = subscriber.getStatus();
        this.repository = repository;
    }

    @Override
    public void execute() {
        subscriber.setStatus(newStatus);
        repository.save(subscriber);
    }

    @Override
    public void undo() {
        subscriber.setStatus(oldStatus);
        repository.save(subscriber);
    }
}