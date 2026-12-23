package tn.scrum.meeting_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import tn.scrum.meeting_service.dto.ContributionInput;
import tn.scrum.meeting_service.dto.ContributionResponse;
import tn.scrum.meeting_service.model.Blocker;
import tn.scrum.meeting_service.model.Contribution;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingParticipant;
import tn.scrum.meeting_service.model.MeetingStatus;
import tn.scrum.meeting_service.repository.BlockerRepository;
import tn.scrum.meeting_service.repository.ContributionRepository;
import tn.scrum.meeting_service.repository.MeetingRepository;
import tn.scrum.meeting_service.security.RoleGuard;

@Service
@Transactional
public class ContributionService {
    private final ContributionRepository contributions;
    private final BlockerRepository blockers;
    private final MeetingRepository meetings;
    private final RoleGuard roleGuard;

    public ContributionService(ContributionRepository contributions, BlockerRepository blockers,
            MeetingRepository meetings, RoleGuard roleGuard) {
        this.contributions = contributions;
        this.blockers = blockers;
        this.meetings = meetings;
        this.roleGuard = roleGuard;
    }

    public record Result(ContributionResponse body, boolean created) {
    }

    public Result submit(Long meetingId, Long memberId, ContributionInput in) {
        roleGuard.requireMember(memberId);
        Meeting meeting = findMeeting(meetingId);
        if (meeting.getStatus() != MeetingStatus.OPEN) {
            throw error(HttpStatus.CONFLICT, "La réunion n'est pas ouverte");
        }
        MeetingParticipant participant = findParticipant(meeting, memberId);
        if (in.hasBlocker() && (in.blockerDescription() == null || in.blockerDescription().isBlank())) {
            throw error(HttpStatus.BAD_REQUEST, "Description du blocage obligatoire");
        }

        Optional<Contribution> existing = contributions.findByMeetingIdAndMemberId(meetingId, memberId);
        boolean created = existing.isEmpty();
        Contribution c = existing.orElseGet(Contribution::new);
        c.setMeeting(meeting);
        c.setMemberId(memberId);
        c.setMemberName(participant.getMemberName());
        c.setAnswers(in.answers());
        c.setHasBlocker(in.hasBlocker());
        c.setBlockerDescription(in.hasBlocker() ? in.blockerDescription() : null);
        if (created)
            c.setSubmittedAt(LocalDateTime.now());
        else
            c.setUpdatedAt(LocalDateTime.now());

        participant.setHasResponded(true); // saved when the transaction ends
        syncBlocker(meeting, participant, in);
        return new Result(ContributionResponse.of(contributions.save(c)), created);
    }

    private void syncBlocker(Meeting meeting, MeetingParticipant p, ContributionInput in) {
        Optional<Blocker> existing = blockers
                .findByMeetingIdAndMemberId(meeting.getId(), p.getMemberId());
        if (!in.hasBlocker()) {
            existing.ifPresent(blockers::delete);
            return;
        }
        Blocker b = existing.orElseGet(Blocker::new);
        b.setMeeting(meeting);
        b.setMemberId(p.getMemberId());
        b.setMemberName(p.getMemberName());
        b.setDescription(in.blockerDescription());
        b.setFromContribution(true);
        if (b.getReportedAt() == null)
            b.setReportedAt(LocalDateTime.now());
        blockers.save(b);
    }

    @Transactional(readOnly = true)
    public List<ContributionResponse> list(Long meetingId, Long memberId) {
        roleGuard.requireScrumMaster(memberId);
        if (!findMeeting(meetingId).getCreatedBy().equals(memberId)) {
            throw error(HttpStatus.FORBIDDEN, "Ce n'est pas votre réunion");
        }
        return contributions.findByMeetingId(meetingId).stream()
                .map(ContributionResponse::of).toList();
    }

    @Transactional(readOnly = true)
    public ContributionResponse mine(Long meetingId, Long memberId) {
        roleGuard.requireMember(memberId);
        findParticipant(findMeeting(meetingId), memberId);
        return contributions.findByMeetingIdAndMemberId(meetingId, memberId)
                .map(ContributionResponse::of)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Aucune contribution"));
    }

    private Meeting findMeeting(Long id) {
        return meetings.findById(id)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Réunion introuvable"));
    }

    private MeetingParticipant findParticipant(Meeting m, Long memberId) {
        return m.getParticipants().stream()
                .filter(p -> p.getMemberId().equals(memberId)).findFirst()
                .orElseThrow(() -> error(HttpStatus.FORBIDDEN, "Vous n'êtes pas invité"));
    }

    private ResponseStatusException error(HttpStatus status, String message) {
        return new ResponseStatusException(status, message);
    }
}
