package com.renault.event;

import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VehicleCreatedEvent {
    private Long id;
    private String brand;
    private String model;
    private Long garageId;
}
