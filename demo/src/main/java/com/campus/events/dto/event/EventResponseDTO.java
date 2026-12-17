package com.campus.events.dto.event;

import com.campus.events.model.enums.EventStatus;
import java.time.LocalDateTime;

public record EventResponseDTO(
        Long id,
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        EventStatus status,
        int totalRegistrations
) {}