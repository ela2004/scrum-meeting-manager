package tn.scrum.notification;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tn.scrum.notification.event.MeetingEvent;

@Component

public class MeetingEventListener {
    private final NotificationService service;

    public MeetingEventListener(NotificationService service) {
        this.service = service;
    }

    @KafkaListener(topics = "meeting-events")
    public void onEvent(MeetingEvent event) {
        for (Long memberId : event.memberIds()) {
            service.createFor(memberId, event); // ignore si (eventId, memberId) existe déjà
        }
    }
}
