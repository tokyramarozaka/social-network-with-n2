package model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class Message {
    private int id;
    private User sender;
    private User receiver;
    private String content;
    private final Instant createdAt;
    private final Instant readAt;

    public Message(int id, User sender, User receiver, String content) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.createdAt = Instant.now();
        this.readAt = null;
    }
}
