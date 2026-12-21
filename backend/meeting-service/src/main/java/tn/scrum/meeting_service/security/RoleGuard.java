package tn.scrum.meeting_service.security;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.client.MemberClient;
import tn.scrum.meeting_service.dto.MemberDto;

@Component
public class RoleGuard {
    private final MemberClient memberClient;

    public RoleGuard(MemberClient memberClient) {
        this.memberClient = memberClient;
    }

    public MemberDto requireMember(Long memberId) {
        return memberClient.findById(memberId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Membre inconnu"));
    }

    public MemberDto requireScrumMaster(Long memberId) {
        MemberDto m = requireMember(memberId);
        if (!"SCRUM_MASTER".equals(m.getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Réservé au Scrum Master");
        }
        return m;
    }
}