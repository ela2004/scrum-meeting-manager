package tn.scrum.meeting_service.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.scrum.meeting_service.dto.MeetingInput;
import tn.scrum.meeting_service.dto.MeetingResponse;
import tn.scrum.meeting_service.dto.ParticipantResponse;
import tn.scrum.meeting_service.dto.StatusChange;
import tn.scrum.meeting_service.service.MeetingService;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
public class MeetingController {
    private final MeetingService service;

    public MeetingController(MeetingService service) { this.service = service; }

    @GetMapping
    public List<MeetingResponse> list(@RequestHeader("X-Member-Id") Long memberId) {
        return service.list(memberId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MeetingResponse create(@RequestHeader("X-Member-Id") Long memberId,
                                  @Valid @RequestBody MeetingInput in) {
        return service.create(memberId, in);
    }

    @GetMapping("/{id}")
    public MeetingResponse get(@PathVariable Long id,
                               @RequestHeader("X-Member-Id") Long memberId) {
        return service.get(id, memberId);
    }

    @PutMapping("/{id}")
    public MeetingResponse update(@PathVariable Long id,
                                  @RequestHeader("X-Member-Id") Long memberId,
                                  @Valid @RequestBody MeetingInput in) {
        return service.update(id, memberId, in);
    }

    @PatchMapping("/{id}/status")
    public MeetingResponse changeStatus(@PathVariable Long id,
                                        @RequestHeader("X-Member-Id") Long memberId,
                                        @Valid @RequestBody StatusChange body) {
        return service.changeStatus(id, memberId, body.getStatus());
    }

    @GetMapping("/{id}/participants")
    public List<ParticipantResponse> participants(@PathVariable Long id,
                                                  @RequestHeader("X-Member-Id") Long memberId) {
        return service.participants(id, memberId);
    }
}