package tn.scrum.meeting_service.dto;

import tn.scrum.meeting_service.model.MeetingStatus;
import tn.scrum.meeting_service.model.MeetingType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class MeetingResponse {
    private Long id;
    private String title;
    private MeetingType type;
    private MeetingStatus status;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String description;
    private LocalDateTime deadline;
    private Long createdBy;
    private List<ParticipantResponse> participants;

    public MeetingResponse() {
    }

    public MeetingResponse(Long id, String title, MeetingType type, MeetingStatus status,
                           LocalDate date, LocalTime startTime, LocalTime endTime,
                           String description, LocalDateTime deadline, Long createdBy,
                           List<ParticipantResponse> participants) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.status = status;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
        this.deadline = deadline;
        this.createdBy = createdBy;
        this.participants = participants;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public MeetingType getType() { return type; }
    public void setType(MeetingType type) { this.type = type; }

    public MeetingStatus getStatus() { return status; }
    public void setStatus(MeetingStatus status) { this.status = status; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }

    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }

    public List<ParticipantResponse> getParticipants() { return participants; }
    public void setParticipants(List<ParticipantResponse> participants) { this.participants = participants; }
}