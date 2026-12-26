package tn.scrum.notification;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    boolean existsByEventIdAndMemberId(String eventId, Long memberId);

    List<Notification> findByMemberIdOrderByCreatedAtDesc(Long memberId);
}
