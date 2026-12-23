package tn.scrum.meeting_service.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingStatus;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MeetingEventPublisherTest {

    @Mock KafkaTemplate<String, MeetingEvent> kafka;
    @InjectMocks MeetingEventPublisher publisher;

    @Test
    void kafkaFailureDoesNotBreakStatusChange() {
        when(kafka.send(anyString(), anyString(), any())).thenThrow(new RuntimeException("Kafka down"));
        Meeting m = new Meeting();
        m.setId(1L);

        assertDoesNotThrow(() -> publisher.publish(m, MeetingStatus.OPEN));
    }
}