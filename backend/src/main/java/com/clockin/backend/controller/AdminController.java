package com.clockin.backend.controller;

import com.clockin.backend.entity.Attendance;
import com.clockin.backend.entity.Employee;
import com.clockin.backend.repository.AttendanceRepository;
import com.clockin.backend.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final EmployeeRepository employeeRepo;
    private final AttendanceRepository attendanceRepo;

    public AdminController(EmployeeRepository employeeRepo,
                           AttendanceRepository attendanceRepo) {
        this.employeeRepo = employeeRepo;
        this.attendanceRepo = attendanceRepo;
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @GetMapping("/attendance")
    public List<Attendance> getAllAttendance() {
        return attendanceRepo.findByDate(LocalDate.now());
    }
}