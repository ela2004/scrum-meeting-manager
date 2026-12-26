package tn.scrum.notification.event;

import java.util.List;

public record MeetingEvent(String eventId, String eventType, Long meetingId,
        String meetingTitle, List<Long> memberIds, String occurredAt) {}

