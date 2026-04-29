package com.renault.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpeningTime {

    private LocalTime startTime;
    private LocalTime endTime;

}
