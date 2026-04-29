package com.renault.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

public enum FuelType {
    PETROL,
    DIESEL,
    ELECTRIC,
    HYBRID_PETROL,
    HYBRID_DIESEL;

    @JsonCreator
    public static FuelType from(String value) {
        for (FuelType t : values()) {
            if (t.name().equalsIgnoreCase(value)) {
                return t;
            }
        }
        throw new IllegalArgumentException(
                "Invalid FuelType: " + value +
                        ". Expected values: " + Arrays.toString(values())
        );
    }
}
