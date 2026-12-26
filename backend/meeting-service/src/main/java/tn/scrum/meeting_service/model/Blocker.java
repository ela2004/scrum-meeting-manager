package tn.scrum.meeting_service.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Blocker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "meeting_id")
    private Meeting meeting;
    private Long memberId;
    private String memberName;
    @Column(length = 2000)
    private String description;
    private LocalDateTime reportedAt;

    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean fromContribution;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public Meeting getMeeting() {
        return meeting;
    }

    public void setMeeting(Meeting meeting) {
        this.meeting = meeting;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public boolean isFromContribution() {
        return fromContribution;
    }

    public void setFromContribution(boolean fromContribution) {
        this.fromContribution = fromContribution;
    }
}