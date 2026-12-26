package tn.scrum.meeting_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.scrum.meeting_service.model.Contribution;

import java.util.List;
import java.util.Optional;

public interface ContributionRepository extends JpaRepository<Contribution, Long> {
    Optional<Contribution> findByMeetingIdAndMemberId(Long meetingId, Long memberId);

    List<Contribution> findByMeetingId(Long meetingId);
}