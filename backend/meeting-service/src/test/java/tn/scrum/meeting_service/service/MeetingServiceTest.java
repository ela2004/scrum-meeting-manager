package tn.scrum.meeting_service.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.client.MemberClient;
import tn.scrum.meeting_service.dto.MeetingInput;
import tn.scrum.meeting_service.kafka.MeetingEventPublisher;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingStatus;
import tn.scrum.meeting_service.model.MeetingType;
import tn.scrum.meeting_service.repository.MeetingRepository;
import tn.scrum.meeting_service.security.RoleGuard;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MeetingServiceTest {

    @Mock
    MeetingRepository repository;
    @Mock
    MemberClient memberClient;
    @Mock
    RoleGuard roleGuard;
    @Mock
    MeetingEventPublisher publisher;
    @InjectMocks
    MeetingService service;

    private Meeting meeting(MeetingStatus status) {
        Meeting m = new Meeting();
        m.setStatus(status);
        m.setCreatedBy(1L);
        return m;
    }

    private MeetingInput input(List<Long> ids) {
        return new MeetingInput("Daily", MeetingType.DAILY_SCRUM, LocalDate.of(2026, 12, 20),
                LocalTime.of(9, 30), LocalTime.of(9, 45), "desc", null, ids);
    }

    @Test
    void validTransitionChangesStatusAndPublishes() {
        Meeting m = meeting(MeetingStatus.DRAFT);
        when(repository.findById(5L)).thenReturn(Optional.of(m));
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        service.changeStatus(5L, 1L, MeetingStatus.SCHEDULED);

        assertEquals(MeetingStatus.SCHEDULED, m.getStatus());
        verify(publisher).publish(m, MeetingStatus.SCHEDULED);
    }

    @Test
    void closedMeetingCannotBeReopened() {
        when(repository.findById(5L)).thenReturn(Optional.of(meeting(MeetingStatus.CLOSED)));

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> service.changeStatus(5L, 1L, MeetingStatus.OPEN));

        assertEquals(HttpStatus.CONFLICT, ex.getStatusCode());
        verify(publisher, never()).publish(any(), any());
    }

    @Test
    void developerCannotCreateMeeting() {
        doThrow(new ResponseStatusException(HttpStatus.FORBIDDEN, "Réservé au Scrum Master"))
                .when(roleGuard).requireScrumMaster(4L);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> service.create(4L, input(List.of())));

        assertEquals(HttpStatus.FORBIDDEN, ex.getStatusCode());
    }

    @Test
    void openMeetingCannotBeUpdated() {
        when(repository.findById(5L)).thenReturn(Optional.of(meeting(MeetingStatus.OPEN)));

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> service.update(5L, 1L, input(List.of())));

        assertEquals(HttpStatus.CONFLICT, ex.getStatusCode());
    }

    @Test
    void unknownMemberIdIsRejected() {
        when(memberClient.findByIds(List.of(99L))).thenReturn(List.of());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> service.create(1L, input(List.of(99L))));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }
}