package com.renault.dto;

import jakarta.validation.constraints.*;

import java.time.DayOfWeek;
import java.util.*;

public record GarageDTO(
        Long id,
        @NotBlank(message = "Name is mandatory")
        String name,
        @NotBlank(message = "Address is mandatory")
        String address,
        @NotBlank(message = "Phone number is mandatory")
        String phoneNumber,
        @NotBlank(message = "Email is mandatory")
        String email,
        @NotEmpty
        Map<DayOfWeek, List<OpeningTimeDTO>> openingTimes) {
        }
