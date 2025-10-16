package com.example.storemanagementbackend.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired; // Added import for LocalTime
import org.springframework.stereotype.Service;

import com.example.storemanagementbackend.model.Attendance;
import com.example.storemanagementbackend.repository.AttendanceRepository;

@Service
public class AttendanceService {

    // Define the cutoff time for late arrival (9:20 AM)
    private static final LocalTime LATE_ARRIVAL_CUTOFF = LocalTime.of(9, 20);

    @Autowired
    private AttendanceRepository attendanceRepository;

    /**
     * Marks an employee's attendance (sign-in or sign-out) for a specific date.
     * The date must be provided in the request or it defaults to today.
     * * @param attendanceRequest The Attendance object containing employeeId, date, and check-in/out times.
     * @return The saved Attendance record.
     */
    public Attendance markAttendance(Attendance attendanceRequest) {
        
        // Ensure the date is set, defaulting to today if not provided
        LocalDate attendanceDate = attendanceRequest.getDate();
        if (attendanceDate == null) {
            attendanceDate = LocalDate.now();
            attendanceRequest.setDate(attendanceDate);
        }

        Optional<Attendance> existingAttendanceOptional = attendanceRepository
                .findByEmployeeIdAndDate(attendanceRequest.getEmployeeId(), attendanceDate);

        Attendance recordToSave;

        if (existingAttendanceOptional.isPresent()) {
            recordToSave = existingAttendanceOptional.get();

            // ✅ Update work location if provided
            if (attendanceRequest.getWorkLocation() != null) {
                recordToSave.setWorkLocation(attendanceRequest.getWorkLocation());
            }

            // Handle Sign-In
            if (attendanceRequest.getCheckInTime() != null && recordToSave.getCheckInTime() == null) {
                recordToSave.setCheckInTime(attendanceRequest.getCheckInTime());
                recordToSave.setStatus("present");
                recordToSave.setWorkHours(0.0);

                // *** NEW LATE ARRIVAL LOGIC (Existing Record) ***
                if (attendanceRequest.getCheckInTime().isAfter(LATE_ARRIVAL_CUTOFF)) {
                    // Assuming the Attendance model has a setArrivalStatus(String) method.
                    recordToSave.setArrivalStatus("Late");
                } else {
                    recordToSave.setArrivalStatus("On-Time");
                }
            }

            // Handle Sign-Out
            if (attendanceRequest.getCheckOutTime() != null &&
                    recordToSave.getCheckInTime() != null &&
                    recordToSave.getCheckOutTime() == null) {

                recordToSave.setCheckOutTime(attendanceRequest.getCheckOutTime());

                long minutesWorked = ChronoUnit.MINUTES.between(
                        recordToSave.getCheckInTime(),
                        recordToSave.getCheckOutTime());
                double hoursWorked = minutesWorked / 60.0;

                if (hoursWorked < 4.5) {
                    recordToSave.setStatus("absent");
                } else if (hoursWorked < 9) {
                    recordToSave.setStatus("half-day");
                } else {
                    recordToSave.setStatus("present");
                }

                // Rounds to one decimal place
                recordToSave.setWorkHours(Math.round(hoursWorked * 10.0) / 10.0); 
            } else if (attendanceRequest.getCheckOutTime() != null &&
                    recordToSave.getCheckInTime() == null) {
                // Check-out without Check-in
                throw new IllegalArgumentException("Cannot sign out without a prior sign-in for the day.");
            }

        } else {
            // New record - must be a check-in or a full record
            recordToSave = new Attendance();
            recordToSave.setEmployeeId(attendanceRequest.getEmployeeId());
            recordToSave.setDate(attendanceDate);
            recordToSave.setWorkHours(0.0);

            // ✅ Set work location from request
            recordToSave.setWorkLocation(attendanceRequest.getWorkLocation());

            if (attendanceRequest.getCheckInTime() != null) {
                recordToSave.setCheckInTime(attendanceRequest.getCheckInTime());
                recordToSave.setStatus("present");
<<<<<<< HEAD

                // *** NEW LATE ARRIVAL LOGIC (New Record) ***
                if (attendanceRequest.getCheckInTime().isAfter(LATE_ARRIVAL_CUTOFF)) {
                    recordToSave.setArrivalStatus("Late");
                } else {
                    recordToSave.setArrivalStatus("On-Time");
=======
                
                // If both Check-in and Check-out are sent in a single request for a new record (e.g., for backdating)
                if (attendanceRequest.getCheckOutTime() != null) {
                    recordToSave.setCheckOutTime(attendanceRequest.getCheckOutTime());
                    
                    long minutesWorked = ChronoUnit.MINUTES.between(
                        recordToSave.getCheckInTime(),
                        recordToSave.getCheckOutTime());
                    double hoursWorked = minutesWorked / 60.0;
                    
                    if (hoursWorked < 4.5) {
                        recordToSave.setStatus("absent");
                    } else if (hoursWorked < 9) {
                        recordToSave.setStatus("half-day");
                    } else {
                        recordToSave.setWorkHours(Math.round(hoursWorked * 10.0) / 10.0);
                        recordToSave.setStatus("present");
                    }
                    recordToSave.setWorkHours(Math.round(hoursWorked * 10.0) / 10.0);
>>>>>>> 8f9f166dcdb424b66710564ca8817830d1431a09
                }

            } else if (attendanceRequest.getCheckOutTime() != null) {
                throw new IllegalArgumentException("Cannot sign out without a prior sign-in.");
            } else {
                // No check-in or check-out, just creating a record (usually an "absent" placeholder)
                recordToSave.setStatus("absent");
                // Default arrival status for someone who hasn't checked in
                recordToSave.setArrivalStatus("N/A");
            }
        }

        if (recordToSave.getStatus() == null && recordToSave.getCheckInTime() != null) {
            recordToSave.setStatus("present");
        }

        return attendanceRepository.save(recordToSave);
    }

    public List<Attendance> getAttendanceByEmployee(String employeeId) {
        return attendanceRepository.findByEmployeeIdOrderByDateDesc(employeeId);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
}