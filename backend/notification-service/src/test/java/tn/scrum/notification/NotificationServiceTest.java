package tn.scrum.notification;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.notification.event.MeetingEvent;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {
    @Mock NotificationRepository repo;
    @InjectMocks NotificationService service;

    private MeetingEvent event(String type, List<Long> ids) {
        return new MeetingEvent("e1", type, 12L, "Daily", ids, null);
    }

    @Test
    void threeMembersGiveThreeNotifications() {
        new MeetingEventListener(service)
                .onEvent(event("MEETING_OPENED", List.of(2L, 4L, 5L)));
        verify(repo, times(3)).save(any());
    }

    @Test
    void replayedEventIsIgnored() {
        when(repo.existsByEventIdAndMemberId("e1", 4L)).thenReturn(true);
        service.createFor(4L, event("MEETING_OPENED", List.of(4L)));
        verify(repo, never()).save(any());
    }

    @Test
    void unknownNotificationGives404() {
        when(repo.findById(999L)).thenReturn(Optional.empty());
        var ex = assertThrows(ResponseStatusException.class,
                () -> service.markAsRead(999L));
        assertEquals(404, ex.getStatusCode().value());
    }

    @ParameterizedTest
    @CsvSource({
            "MEETING_INVITED,Invitation à une réunion",
            "MEETING_OPENED,Réunion ouverte",
            "MEETING_CLOSED,Réunion clôturée",
            "MEETING_CANCELLED,Réunion annulée"
    })
    void titleMatchesType(String type, String title) {
        service.createFor(4L, event(type, List.of(4L)));
        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(repo).save(captor.capture());
        assertEquals(title, captor.getValue().getTitle());
        assertEquals("« Daily » : " + title, captor.getValue().getMessage());
    }
}