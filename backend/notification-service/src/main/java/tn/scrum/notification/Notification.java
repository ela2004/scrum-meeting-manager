package tn.scrum.notification;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import tn.scrum.notification.event.MeetingEvent;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "eventId", "memberId" }))
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long memberId;
    private String eventId;
    private String type;
    private String title;
    @Column(length = 1000)
    private String message;
    private Long meetingId;
    @Column(name = "is_read")
    private boolean read;
    private LocalDateTime createdAt;

    protected Notification() {
    }

    public Notification(Long memberId, MeetingEvent e, String title, String message) {
        this.memberId = memberId;
        this.eventId = e.eventId();
        this.type = e.eventType();
        this.meetingId = e.meetingId();
        this.title = title;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public void markRead() {
        read = true;
    }

    public Long getId() {
        return id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public Long getMeetingId() {
        return meetingId;
    }

    public boolean isRead() {
        return read;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}