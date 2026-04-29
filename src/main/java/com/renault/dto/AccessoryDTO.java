package com.renault.dto;

import com.renault.model.enums.AccessoryType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record AccessoryDTO(
        Long id,
        @NotBlank(message = "Name is mandatory")
        String name,
        @NotBlank(message = "Description is mandatory")
        String description,
        @NotNull(message = "Price is mandatory")
        BigDecimal price,
        @NotBlank(message = "Type is mandatory")
        AccessoryType type,
        @NotNull(message = "Vehicle Id is mandatory")
        @Positive(message = "Garage ID must be positive")
        Long vehicleId
) {
}
