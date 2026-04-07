package com.clockin.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private LocalTime punchIn;

    private LocalTime punchOut;

    private Boolean isLate;

    private Double workHours;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
}
