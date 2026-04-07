package com.clockin.backend.controller;

import com.clockin.backend.dto.SummaryResponse;
import com.clockin.backend.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/punch")
    public String punch(
            @RequestParam Long employeeId,
            @RequestParam String time,
            @RequestParam String type
    ) {
        return service.punch(employeeId, time, type);
    }

    @GetMapping("/summary")
    public SummaryResponse getSummary() {
        return service.getSummary();
    }
}
