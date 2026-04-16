package com.smartcampus.event;

import com.smartcampus.entity.Ticket;
import com.smartcampus.entity.User;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class CommentAddedEvent extends ApplicationEvent {
    private final Ticket ticket;
    private final User commenter;

    public CommentAddedEvent(Object source, Ticket ticket, User commenter) {
        super(source);
        this.ticket = ticket;
        this.commenter = commenter;
    }
}
