package com.renault.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalTime;

public record OpeningTimeDTO(
        @NotBlank(message = "Start time is mandatory")
        LocalTime startTime,
        @NotBlank(message = "End time is mandatory")
        LocalTime endTime) {
}
