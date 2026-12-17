package com.campus.events.dto.registration;

import com.campus.events.model.enums.RegistrationStatus;
import java.time.LocalDate;

public record RegistrationResponseDTO(
        Long id,
        LocalDate registrationDate,
        RegistrationStatus status,
        Long eventId,
        String eventTitle,
        Long participantId,
        String participantName,
        String participantEmail
) {}