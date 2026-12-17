package com.campus.events.dto.participant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParticipantRequestDTO(
        @NotBlank(message = "El nom és obligatori")
        @Size(max = 100, message = "El nom no pot superar els 100 caràcters")
        String name,

        @NotBlank(message = "El correu electrònic és obligatori")
        @Email(message = "El format del correu electrònic no és vàlid")
        String email
) {}