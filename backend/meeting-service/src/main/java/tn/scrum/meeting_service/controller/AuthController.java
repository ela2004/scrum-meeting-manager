package tn.scrum.meeting_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.scrum.meeting_service.dto.LoginRequest;
import tn.scrum.meeting_service.client.MemberClient;
import tn.scrum.meeting_service.dto.MemberDto;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final MemberClient memberClient;

    public AuthController(MemberClient memberClient) { this.memberClient = memberClient; }

    @PostMapping("/login")
    public MemberDto login(@RequestBody LoginRequest req) {
        return memberClient.authenticate(req.getEmail(), req.getPassword())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "E-mail ou mot de passe incorrect"));
    }
}