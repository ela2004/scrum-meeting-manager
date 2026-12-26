package tn.scrum.meeting_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import tn.scrum.meeting_service.dto.ContributionInput;
import tn.scrum.meeting_service.dto.ContributionResponse;
import tn.scrum.meeting_service.service.ContributionService;

@RestController
@RequestMapping("/api/meetings/{id}/contributions")
public class ContributionController {
    private final ContributionService service;

    public ContributionController(ContributionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ContributionResponse> submit(@PathVariable Long id,
            @RequestHeader("X-Member-Id") Long memberId, @Valid @RequestBody ContributionInput in) {
        var result = service.submit(id, memberId, in);
        return ResponseEntity.status(result.created() ? HttpStatus.CREATED : HttpStatus.OK)
                .body(result.body());
    }

    @GetMapping
    public List<ContributionResponse> list(@PathVariable Long id,
            @RequestHeader("X-Member-Id") Long memberId) {
        return service.list(id, memberId);
    }

    @GetMapping("/me")
    public ContributionResponse mine(@PathVariable Long id,
            @RequestHeader("X-Member-Id") Long memberId) {
        return service.mine(id, memberId);
    }
}