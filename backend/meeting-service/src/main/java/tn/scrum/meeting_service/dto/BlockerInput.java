package tn.scrum.meeting_service.dto;

import jakarta.validation.constraints.NotBlank;

public record BlockerInput(@NotBlank String description) {
}
