package tn.scrum.meeting_service.dto;

import java.util.Map;

import jakarta.validation.constraints.NotNull;

public record ContributionInput(@NotNull Map<String, String> answers,
        boolean hasBlocker, String blockerDescription) {
}
