package com.renault.dto;

import com.renault.model.enums.FuelType;
import jakarta.validation.constraints.*;

public record VehicleDTO(
        Long id,
        @NotBlank(message = "Brand is mandatory")
        String brand,
        @NotNull(message = "Manufacture year is mandatory")
        @Positive(message = "Manufacture year must be positive")
        @Min(value = 1900, message = "Manufacture year must be after 1900")
        int manufactureYear,
        @NotNull(message = "Fuel type is mandatory")
        FuelType fuelType,
        @NotBlank(message = "Model is mandatory")
        String model,
        @NotNull(message = "Garage ID is mandatory")
        @Positive(message = "Garage ID must be positive")
        Long garageId
) {
}
