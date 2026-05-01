package com.renault.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.*;

@Entity(name = "opening_time")
@Table(name = "opening_times")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpeningTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DayOfWeek dayOfWeek;

    private LocalTime startTime;
    private LocalTime endTime;

    @ManyToOne
    @JoinColumn(name = "garage_id")
    private Garage garage;

}
