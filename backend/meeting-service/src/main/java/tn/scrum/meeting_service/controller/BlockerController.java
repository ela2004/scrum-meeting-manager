package tn.scrum.meeting_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import tn.scrum.meeting_service.dto.BlockerInput;
import tn.scrum.meeting_service.dto.BlockerResponse;
import tn.scrum.meeting_service.service.BlockerService;

@RestController
@RequestMapping("/api")
public class BlockerController {
    private final BlockerService service;

    public BlockerController(BlockerService service) {
        this.service = service;
    }

    @PostMapping("/meetings/{id}/blockers")
    @ResponseStatus(HttpStatus.CREATED)
    public BlockerResponse report(@PathVariable Long id,
            @RequestHeader("X-Member-Id") Long memberId, @Valid @RequestBody BlockerInput in) {
        return service.report(id, memberId, in);
    }

    @GetMapping("/blockers")
    public List<BlockerResponse> list(@RequestHeader("X-Member-Id") Long memberId) {
        return service.list(memberId);
    }
}
