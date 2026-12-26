package tn.scrum.meeting_service.dto;

import jakarta.validation.constraints.NotNull;
import tn.scrum.meeting_service.model.MeetingStatus;

import java.util.Objects;

public class StatusChange {
    @NotNull
    private MeetingStatus status;

    public StatusChange() {
    }

    public StatusChange(MeetingStatus status) {
        this.status = status;
    }

    public MeetingStatus getStatus() {
        return status;
    }

    public void setStatus(MeetingStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StatusChange that)) return false;
        return status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }

    @Override
    public String toString() {
        return "StatusChange{" +
                "status=" + status +
                '}';
    }
}
