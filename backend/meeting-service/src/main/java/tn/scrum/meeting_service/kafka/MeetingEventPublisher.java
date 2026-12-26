package tn.scrum.meeting_service.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingParticipant;
import tn.scrum.meeting_service.model.MeetingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
public class MeetingEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(MeetingEventPublisher.class);
    private final KafkaTemplate<String, MeetingEvent> kafka;

    public MeetingEventPublisher(KafkaTemplate<String, MeetingEvent> kafka) {
        this.kafka = kafka;
    }

    public void publish(Meeting m, MeetingStatus newStatus) {
        String type = switch (newStatus) {
            case SCHEDULED -> "MEETING_INVITED";
            case OPEN -> "MEETING_OPENED";
            case CLOSED -> "MEETING_CLOSED";
            case CANCELLED -> "MEETING_CANCELLED";
            default -> null;
        };
        if (type == null) return;
        try {
            List<Long> ids = m.getParticipants().stream()
                    .map(MeetingParticipant::getMemberId).toList();
            kafka.send("meeting-events", String.valueOf(m.getId()),
                    new MeetingEvent(UUID.randomUUID().toString(), type, m.getId(),
                            m.getTitle(), ids, LocalDateTime.now().toString()));
        } catch (Exception e) {
            log.error("Échec de publication Kafka pour la réunion {}", m.getId(), e);
        }
    }
}