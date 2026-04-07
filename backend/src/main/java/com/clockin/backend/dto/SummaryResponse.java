package com.clockin.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SummaryResponse {

    private int totalEmployees;
    private int presentToday;
    private List<String> lateEmployees;
    private double averageWorkHours;
}
