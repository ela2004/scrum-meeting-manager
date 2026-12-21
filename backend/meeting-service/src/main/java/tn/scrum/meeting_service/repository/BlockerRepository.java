package tn.scrum.meeting_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.scrum.meeting_service.model.Blocker;

import java.util.List;
import java.util.Optional;

public interface BlockerRepository extends JpaRepository<Blocker, Long> {
    List<Blocker> findByMemberId(Long memberId);
    List<Blocker> findByMeetingCreatedBy(Long scrumMasterId);
    Optional<Blocker> findByMeetingIdAndMemberId(Long meetingId, Long memberId);
}