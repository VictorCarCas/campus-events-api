package com.campus.events.dto.registration;

import com.campus.events.model.enums.RegistrationStatus;
import jakarta.validation.constraints.NotNull;

public record RegistrationUpdateDTO(
        @NotNull(message = "L'estat de la inscripció és obligatori")
        RegistrationStatus status
) {}