package tn.scrum.meeting_service.controller;

import org.springframework.web.bind.annotation.*;
import tn.scrum.meeting_service.client.MemberClient;
import tn.scrum.meeting_service.dto.MemberDto;
import tn.scrum.meeting_service.security.RoleGuard;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberClient memberClient;
    private final RoleGuard roleGuard;

    public MemberController(MemberClient memberClient, RoleGuard roleGuard) {
        this.memberClient = memberClient;
        this.roleGuard = roleGuard;
    }

    @GetMapping
    public List<MemberDto> list(@RequestHeader("X-Member-Id") Long memberId) {
        roleGuard.requireScrumMaster(memberId);
        return memberClient.listAll();
    }
}