package tn.scrum.meeting_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.dto.ContributionInput;
import tn.scrum.meeting_service.model.*;
import tn.scrum.meeting_service.repository.BlockerRepository;
import tn.scrum.meeting_service.repository.ContributionRepository;
import tn.scrum.meeting_service.repository.MeetingRepository;
import tn.scrum.meeting_service.security.RoleGuard;

@ExtendWith(MockitoExtension.class)
class ContributionServiceTest {
    @Mock
    ContributionRepository contributions;
    @Mock
    BlockerRepository blockers;
    @Mock
    MeetingRepository meetings;
    @Mock
    RoleGuard roleGuard;
    @Mock
    Meeting meeting;
    @Mock
    MeetingParticipant participant;
    @InjectMocks
    ContributionService service;

    private final ContributionInput noBlocker =
            new ContributionInput(Map.of(), false, null);

    private void meetingIs(MeetingStatus status) {
        when(meetings.findById(12L)).thenReturn(Optional.of(meeting));
        when(meeting.getStatus()).thenReturn(status);
    }

    private void invited() {
        meetingIs(MeetingStatus.OPEN);
        when(meeting.getParticipants()).thenReturn(List.of(participant));
        when(participant.getMemberId()).thenReturn(5L);
    }

    private int statusOf(ContributionInput in) {
        return assertThrows(ResponseStatusException.class,
                () -> service.submit(12L, 5L, in)).getStatusCode().value();
    }

    @Test
    void closedMeetingIsRejected() {
        meetingIs(MeetingStatus.CLOSED);
        assertEquals(409, statusOf(noBlocker));
    }

    @Test
    void uninvitedMemberIsRejected() {
        meetingIs(MeetingStatus.OPEN);
        when(meeting.getParticipants()).thenReturn(List.of());
        assertEquals(403, statusOf(noBlocker));
    }

    @Test
    void blockerNeedsDescription() {
        invited();
        assertEquals(400, statusOf(new ContributionInput(Map.of(), true, " ")));
    }

    @Test
    void secondSubmissionUpdatesAndRemovesBlocker() {
        invited();
        Contribution old = new Contribution();
        Blocker blocker = new Blocker();
        when(contributions.findByMeetingIdAndMemberId(12L, 5L))
                .thenReturn(Optional.of(old));
        when(blockers.findByMeetingIdAndMemberId(anyLong(), eq(5L)))
                .thenReturn(Optional.of(blocker));
        when(contributions.save(old)).thenReturn(old);

        var result = service.submit(12L, 5L, noBlocker);

        assertFalse(result.created());
        verify(contributions).save(old);
        verify(blockers).delete(blocker);
    }
}