package com.clockin.backend.service;

import com.clockin.backend.dto.SummaryResponse;
import com.clockin.backend.entity.Attendance;
import com.clockin.backend.entity.Employee;
import com.clockin.backend.repository.AttendanceRepository;
import com.clockin.backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final EmployeeRepository employeeRepo;

    public AttendanceService(AttendanceRepository attendanceRepo, EmployeeRepository employeeRepo) {
        this.attendanceRepo = attendanceRepo;
        this.employeeRepo = employeeRepo;
    }

    public String punch(Long employeeId, String time, String type) {

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        LocalDate today = LocalDate.now();
        LocalTime inputTime = LocalTime.parse(time);

        Attendance attendance = attendanceRepo
                .findByEmployeeAndDate(employee, today)
                .orElse(null);

        if (type.equals("IN")) {

            if (attendance != null) {
                return "Already punched IN";
            }

            attendance = new Attendance();
            attendance.setEmployee(employee);
            attendance.setDate(today);
            attendance.setPunchIn(inputTime);

            // Late logic
            if (inputTime.isAfter(LocalTime.of(9, 15))) {
                attendance.setIsLate(true);
            } else {
                attendance.setIsLate(false);
            }

            attendanceRepo.save(attendance);
            return "Punch IN recorded";

        } else {

            if (attendance == null || attendance.getPunchIn() == null) {
                return "Punch IN first";
            }

            if (attendance.getPunchOut() != null) {
                return "Already punched OUT";
            }

            attendance.setPunchOut(inputTime);

            // Work hours calculation
            double hours = Duration.between(attendance.getPunchIn(), inputTime).toMinutes() / 60.0;
            attendance.setWorkHours(hours);

            attendanceRepo.save(attendance);
            return "Punch OUT recorded";
        }
    }

    public List<Attendance> getTodayAttendance() {
        return attendanceRepo.findByDate(LocalDate.now());
    }

    public SummaryResponse getSummary() {

        List<Attendance> list = attendanceRepo.findByDate(LocalDate.now());

        int total = list.size();

        int present = (int) list.stream()
                .filter(a -> a.getPunchIn() != null)
                .count();

        List<String> lateEmployees = list.stream()
                .filter(a -> Boolean.TRUE.equals(a.getIsLate()))
                .map(a -> a.getEmployee().getName())
                .toList();

        double avg = list.stream()
                .filter(a -> a.getWorkHours() != null)
                .mapToDouble(Attendance::getWorkHours)
                .average()
                .orElse(0.0);

        return new SummaryResponse(total, present, lateEmployees, avg);
    }
}