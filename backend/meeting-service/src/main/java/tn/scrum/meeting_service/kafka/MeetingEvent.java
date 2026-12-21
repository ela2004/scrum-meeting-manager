package tn.scrum.meeting_service.kafka;

import java.util.List;

public class MeetingEvent {
    private String eventId;
    private String eventType;
    private Long meetingId;
    private String meetingTitle;
    private List<Long> memberIds;
    private String occurredAt;

    public MeetingEvent() {
    }

    public MeetingEvent(String eventId, String eventType, Long meetingId,
                        String meetingTitle, List<Long> memberIds, String occurredAt) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.meetingId = meetingId;
        this.meetingTitle = meetingTitle;
        this.memberIds = memberIds;
        this.occurredAt = occurredAt;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public Long getMeetingId() { return meetingId; }
    public void setMeetingId(Long meetingId) { this.meetingId = meetingId; }

    public String getMeetingTitle() { return meetingTitle; }
    public void setMeetingTitle(String meetingTitle) { this.meetingTitle = meetingTitle; }

    public List<Long> getMemberIds() { return memberIds; }
    public void setMemberIds(List<Long> memberIds) { this.memberIds = memberIds; }

    public String getOccurredAt() { return occurredAt; }
    public void setOccurredAt(String occurredAt) { this.occurredAt = occurredAt; }
}