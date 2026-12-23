package tn.scrum.meeting_service.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Entity
public class Contribution {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "meeting_id")
    private Meeting meeting;
    private Long memberId;
    private String memberName;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> answers = new HashMap<>();
    private boolean hasBlocker;
    @Column(length = 2000) private String blockerDescription;
    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;
    // + getters et setters
}