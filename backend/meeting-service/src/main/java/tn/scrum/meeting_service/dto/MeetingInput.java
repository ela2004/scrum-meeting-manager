package tn.scrum.meeting_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.scrum.meeting_service.model.MeetingType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

public class MeetingInput {
    @NotBlank
    private String title;

    @NotNull
    private MeetingType type;

    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    private String description;

    private LocalDateTime deadline;

    private List<Long> participantIds;

    public MeetingInput() {
    }

    public MeetingInput(
            String title,
            MeetingType type,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String description,
            LocalDateTime deadline,
            List<Long> participantIds
    ) {
        this.title = title;
        this.type = type;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
        this.deadline = deadline;
        this.participantIds = participantIds;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public MeetingType getType() {
        return type;
    }

    public void setType(MeetingType type) {
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public List<Long> getParticipantIds() {
        return participantIds;
    }

    public void setParticipantIds(List<Long> participantIds) {
        this.participantIds = participantIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MeetingInput that)) return false;
        return Objects.equals(title, that.title)
                && type == that.type
                && Objects.equals(date, that.date)
                && Objects.equals(startTime, that.startTime)
                && Objects.equals(endTime, that.endTime)
                && Objects.equals(description, that.description)
                && Objects.equals(deadline, that.deadline)
                && Objects.equals(participantIds, that.participantIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, type, date, startTime, endTime, description, deadline, participantIds);
    }

    @Override
    public String toString() {
        return "MeetingInput{" +
                "title='" + title + '\'' +
                ", type=" + type +
                ", date=" + date +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", description='" + description + '\'' +
                ", deadline=" + deadline +
                ", participantIds=" + participantIds +
                '}';
    }
}
