package tn.scrum.meeting_service.dto;

import java.time.LocalDateTime;

import tn.scrum.meeting_service.model.Blocker;

public record BlockerResponse(Long id, Long meetingId, String meetingTitle, Long memberId, String memberName,
        String description, LocalDateTime reportedAt) {
    public static BlockerResponse of(Blocker b) {
        return new BlockerResponse(b.getId(), b.getMeeting().getId(), b.getMeeting().getTitle(),
                b.getMemberId(), b.getMemberName(), b.getDescription(), b.getReportedAt());
    }
}
