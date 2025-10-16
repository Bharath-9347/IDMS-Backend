package com.example.storemanagementbackend.model;

<<<<<<< HEAD
=======
import com.fasterxml.jackson.annotation.JsonIgnore;
>>>>>>> 8f9f166dcdb424b66710564ca8817830d1431a09
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
<<<<<<< HEAD
import jakarta.persistence.Table;
=======
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType; // Import FetchType

>>>>>>> 8f9f166dcdb424b66710564ca8817830d1431a09
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String employeeId;

    @Column(nullable = false)
    private String employeeName;

    @Column(unique = true, nullable = false)
    private String email;

<<<<<<< HEAD
    // --- Payroll-Specific Fields ---

=======
    // --- Organizational Details ---
>>>>>>> 8f9f166dcdb424b66710564ca8817830d1431a09
    @Column(nullable = true)
    private String position;

    @Column(nullable = true)
    private String department;

    @Column(nullable = true)
<<<<<<< HEAD
    private String designation; // Corresponds to PayslipData.employee.designation

    @Column(nullable = true)
    private LocalDate joiningDate; // Corresponds to PayslipData.employee.joiningDate

    @Column(nullable = true)
    private String location; // Corresponds to PayslipData.employee.location

    // --- Sensitive Financial Data ---
    // Note: In a production system, these should be encrypted or tokenized.
    // For simplicity in this example, they are stored as strings.

    @Column(nullable = true)
    private String bankName; // From PayslipData.employee.bank
    
    @Column(nullable = true)
    private String bankAccount; // From PayslipData.employee.bank (e.g., "XXXX2345")

    @Column(nullable = true)
    private String pfNumber; // From PayslipData.employee.pf

    @Column(nullable = true)
    private String uan; // From PayslipData.employee.uan

    // --- General Employee Fields ---

    @Column(nullable = true)
    private String phoneNumber;

    @Column(nullable = true)
    private String bloodGroup;

    @Column(nullable = true)
    private String profilePhotoUrl;

    @Column(nullable = true)
    private String profilePhotoPublicId;

    @Column(columnDefinition = "TEXT", nullable = true)
    private String currentAddress;

    @Column(columnDefinition = "TEXT", nullable = true)
    private String permanentAddress;

    @Column(nullable = true)
    private String password;
=======
    private String designation; // Restored Designation field

    @Column(nullable = true)
    private LocalDate joiningDate;
>>>>>>> 8f9f166dcdb424b66710564ca8817830d1431a09

    @Column(nullable = true)
    private String location; // Restored Location field

    // --- NEW: PAYSLIP BASE SALARY (Gross Monthly Salary) ---
    // Required for payslip calculation logic (50% Basic, 40% HRA)
    @Column(name = "gross_monthly_salary", nullable = false)
    private double grossMonthlySalary;

    // --- NEW: PAN Number (Often stored on Employee entity) ---
    @Column(name = "pan", unique = true, nullable = true)
    private String pan; 

    // --- Relationship to BankDetail (Inverse Side) ---
    // CRITICAL FIX: Changed FetchType to EAGER to ensure bank details are loaded
    // whenever the Employee entity is fetched for payslip generation.
    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.EAGER) 
    @JsonIgnore
    private BankDetail bankDetail;

    // --- General Employee Fields ---
    @Column(nullable = true)
    private String phoneNumber;

    @Column(nullable = true)
    private LocalDate dateOfBirth; // Restored Date of Birth field

    @Column(nullable = true)
    private String bloodGroup;

    @Column(nullable = true)
    private String profilePhotoUrl;

    @Column(nullable = true)
    private String profilePhotoPublicId;

    @Column(columnDefinition = "TEXT", nullable = true)
    private String currentAddress;

    @Column(columnDefinition = "TEXT", nullable = true)
    private String permanentAddress;

    @Column(nullable = true)
    private String password;

    @Column(nullable = true)
    private LocalDate relievingDate;

    @Column(nullable = true)
    private String status;
}
