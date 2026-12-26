package tn.scrum.notification;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.notification.event.MeetingEvent;

@Service
public class NotificationService {
    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public void createFor(Long memberId, MeetingEvent e) {
        if (repo.existsByEventIdAndMemberId(e.eventId(), memberId))
            return;
        String title = switch (e.eventType()) {
            case "MEETING_INVITED" -> "Invitation à une réunion";
            case "MEETING_OPENED" -> "Réunion ouverte";
            case "MEETING_CLOSED" -> "Réunion clôturée";
            case "MEETING_CANCELLED" -> "Réunion annulée";
            default -> "Notification";
        };
        String message = "« " + e.meetingTitle() + " » : " + title;
        repo.save(new Notification(memberId, e, title, message));
    }

    public List<Notification> list(Long memberId) {
        return repo.findByMemberIdOrderByCreatedAtDesc(memberId);
    }

    @Transactional
    public Notification markAsRead(Long id) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification introuvable"));
        n.markRead();
        return n;
    }
}