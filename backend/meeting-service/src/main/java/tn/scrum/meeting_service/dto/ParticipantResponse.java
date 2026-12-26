package tn.scrum.meeting_service.dto;

public class ParticipantResponse {
    private Long memberId;
    private String name;
    private boolean hasResponded;

    public ParticipantResponse() {
    }

    public ParticipantResponse(Long memberId, String name, boolean hasResponded) {
        this.memberId = memberId;
        this.name = name;
        this.hasResponded = hasResponded;
    }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Jackson produit bien la clé JSON "hasResponded" à partir de isHasResponded()
    public boolean isHasResponded() { return hasResponded; }
    public void setHasResponded(boolean hasResponded) { this.hasResponded = hasResponded; }
}