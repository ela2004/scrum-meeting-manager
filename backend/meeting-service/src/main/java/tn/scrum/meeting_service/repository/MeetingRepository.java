package tn.scrum.meeting_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.scrum.meeting_service.model.Meeting;
import tn.scrum.meeting_service.model.MeetingStatus;

import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByCreatedBy(Long memberId);

    List<Meeting> findDistinctByParticipants_MemberIdAndStatusNot(Long memberId, MeetingStatus status);
}