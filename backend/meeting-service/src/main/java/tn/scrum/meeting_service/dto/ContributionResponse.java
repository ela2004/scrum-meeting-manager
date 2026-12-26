package tn.scrum.meeting_service.dto;

import java.time.LocalDateTime;
import java.util.Map;

import tn.scrum.meeting_service.model.Contribution;

public record ContributionResponse(Long id, Long meetingId, Long memberId, String memberName,
        Map<String, String> answers, boolean hasBlocker, String blockerDescription,
        LocalDateTime submittedAt, LocalDateTime updatedAt) {
    public static ContributionResponse of(Contribution c) {
        return new ContributionResponse(c.getId(), c.getMeeting().getId(), c.getMemberId(),
                c.getMemberName(), c.getAnswers(), c.isHasBlocker(), c.getBlockerDescription(),
                c.getSubmittedAt(), c.getUpdatedAt());
    }
}
