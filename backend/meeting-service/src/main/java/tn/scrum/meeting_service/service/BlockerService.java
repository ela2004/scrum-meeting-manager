package tn.scrum.meeting_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import tn.scrum.meeting_service.dto.BlockerInput;
import tn.scrum.meeting_service.dto.BlockerResponse;
import tn.scrum.meeting_service.dto.MemberDto;
import tn.scrum.meeting_service.model.Blocker;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingParticipant;
import tn.scrum.meeting_service.model.MeetingStatus;
import tn.scrum.meeting_service.repository.BlockerRepository;
import tn.scrum.meeting_service.repository.MeetingRepository;
import tn.scrum.meeting_service.security.RoleGuard;

@Service
@Transactional
public class BlockerService {
    private final BlockerRepository blockers;
    private final MeetingRepository meetings;
    private final RoleGuard roleGuard;

    public BlockerService(BlockerRepository blockers, MeetingRepository meetings, RoleGuard roleGuard) {
        this.blockers = blockers;
        this.meetings = meetings;
        this.roleGuard = roleGuard;
    }

    public BlockerResponse report(Long meetingId, Long memberId, BlockerInput in) {
        roleGuard.requireMember(memberId);
        Meeting meeting = meetings.findById(meetingId)
                .filter(m -> m.getStatus() != MeetingStatus.DRAFT)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Réunion introuvable"));
        MeetingParticipant p = meeting.getParticipants().stream()
                .filter(x -> x.getMemberId().equals(memberId)).findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous n'êtes pas invité"));

        Blocker b = new Blocker();
        b.setMeeting(meeting);
        b.setMemberId(memberId);
        b.setMemberName(p.getMemberName());
        b.setDescription(in.description());
        b.setReportedAt(LocalDateTime.now());
        return BlockerResponse.of(blockers.save(b));
    }

    @Transactional(readOnly = true)
    public List<BlockerResponse> list(Long memberId) {
        MemberDto member = roleGuard.requireMember(memberId);
        List<Blocker> found = "SCRUM_MASTER".equals(member.getRole())
                ? blockers.findByMeetingCreatedBy(memberId)
                : blockers.findByMemberId(memberId);
        return found.stream().map(BlockerResponse::of).toList();
    }
}
