package com.campus.events.dto.registration;

import jakarta.validation.constraints.NotNull;

public record RegistrationRequestDTO(
        @NotNull(message = "L'ID del participant és obligatori")
        Long participantId
) {}