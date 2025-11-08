package entity;

import java.time.LocalDateTime;

public class AuditRecord {
    private String id;
    private User user;
    private ActionType action;
    private LocalDateTime timestamp;

    public AuditRecord(User user, ActionType action) {
        this.user = user;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Пользователь=" + user.getUsername() +
                ", действие=" + action +
                ", время=" + timestamp;
    }
}

