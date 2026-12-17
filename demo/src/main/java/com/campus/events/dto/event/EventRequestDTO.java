package com.campus.events.dto.event;

import com.campus.events.model.enums.EventStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record EventRequestDTO(
        @NotBlank(message = "El títol no pot estar buit")
        @Size(max = 150, message = "El títol no pot superar els 150 caràcters")
        String title,

        @Size(max = 1000, message = "La descripció no pot superar els 1000 caràcters")
        String description,

        @NotBlank(message = "El lloc de celebració no pot estar buit")
        String location,

        @NotNull(message = "La data i hora d'inici és obligatòria")
        LocalDateTime startDateTime,

        @NotNull(message = "La data i hora de finalització és obligatòria")
        LocalDateTime endDateTime,

        EventStatus status
) {
    @AssertTrue(message = "La data de finalització ha de ser posterior a la data d'inici")
    public boolean isEndDateAfterStartDate() {
        if (startDateTime == null || endDateTime == null) {
            return true;
        }
        return endDateTime.isAfter(startDateTime);
    }
}