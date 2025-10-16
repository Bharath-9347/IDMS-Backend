// // package com.example.storemanagementbackend.service;

// // import com.example.storemanagementbackend.model.Report;
// // import com.example.storemanagementbackend.repository.ReportRepository;
// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.stereotype.Service;

// // import java.util.List;
// // import java.util.Optional;

// // @Service
// // public class ReportService {

// //     @Autowired
// //     private ReportRepository reportRepository;

// //     public List<Report> getAllReports() {
// //         return reportRepository.findAll();
// //     }

// //     public Optional<Report> getReportById(Long id) {
// //         return reportRepository.findById(id);
// //     }

// //     public Report createReport(Report report) {
// //         // You can add business logic here before saving, e.g., validation
// //         // Ensure date is set if not already provided (e.g., from client)
// //         if (report.getDate() == null) {
// //             report.setDate(java.time.LocalDate.now());
// //         }
// //         if (report.getStatus() == null || report.getStatus().isEmpty()) {
// //             report.setStatus("draft"); // Default status if not provided
// //         }
// //         return reportRepository.save(report);
// //     }

// //     public Report updateReport(Long id, Report reportDetails) {
// //         Optional<Report> optionalReport = reportRepository.findById(id);
// //         if (optionalReport.isPresent()) {
// //             Report existingReport = optionalReport.get();
// //             existingReport.setType(reportDetails.getType());
// //             existingReport.setSubtype(reportDetails.getSubtype());
// //             existingReport.setTitle(reportDetails.getTitle());
// //             existingReport.setDate(reportDetails.getDate());
// //             existingReport.setStatus(reportDetails.getStatus());
// //             existingReport.setSubmittedBy(reportDetails.getSubmittedBy());
// //             existingReport.setApprovedBy(reportDetails.getApprovedBy());
// //             existingReport.setApprovedDate(reportDetails.getApprovedDate());
// //             existingReport.setAttachments(reportDetails.getAttachments());
// //             return reportRepository.save(existingReport);
// //         } else {
// //             throw new RuntimeException("Report not found with id " + id);
// //         }
// //     }

// //     public void deleteReport(Long id) {
// //         reportRepository.deleteById(id);
// //     }

// //     public List<Report> getReportsByType(String type) {
// //         return reportRepository.findByType(type);
// //     }

// //     public List<Report> getReportsByTypeAndSubtype(String type, String subtype) {
// //         return reportRepository.findByTypeAndSubtype(type, subtype);
// //     }

// //     public List<Report> getReportsByEmployeeId(String employeeId) {
// //         return reportRepository.findBySubmittedBy(employeeId);
// //     }
// // }

// package com.example.storemanagementbackend.service;

// import com.example.storemanagementbackend.model.Report;
// import com.example.storemanagementbackend.repository.ReportRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;
// import java.time.LocalDate;

// @Service
// public class ReportService {

//     @Autowired
//     private ReportRepository reportRepository;

//     public List<Report> getAllReports() {
//         return reportRepository.findAll();
//     }

//     public Optional<Report> getReportById(Long id) {
//         return reportRepository.findById(id);
//     }

//     public Report createReport(Report report) {
//         // You can add business logic here before saving, e.g., validation
//         if (report.getDate() == null) {
//             report.setDate(LocalDate.now());
//         }
//         if (report.getStatus() == null || report.getStatus().isEmpty()) {
//             report.setStatus("submitted"); // Default status is submitted as per your frontend
//         }

//         // The model now has all the fields from the DTO, so we can save it directly.
//         // Spring Data JPA handles null values by leaving the columns as null.
//         return reportRepository.save(report);
//     }

//     public Report updateReport(Long id, Report reportDetails) {
//         Optional<Report> optionalReport = reportRepository.findById(id);
//         if (optionalReport.isPresent()) {
//             Report existingReport = optionalReport.get();
//             existingReport.setType(reportDetails.getType());
//             existingReport.setSubtype(reportDetails.getSubtype());
//             existingReport.setTitle(reportDetails.getTitle());
//             existingReport.setDate(reportDetails.getDate());
//             existingReport.setStatus(reportDetails.getStatus());
//             existingReport.setSubmittedBy(reportDetails.getSubmittedBy());
//             existingReport.setApprovedBy(reportDetails.getApprovedBy());
//             existingReport.setApprovedDate(reportDetails.getApprovedDate());
//             existingReport.setAttachments(reportDetails.getAttachments());
            
//             // Update all specific report fields
//             existingReport.setCustomerName(reportDetails.getCustomerName());
//             existingReport.setDesignation(reportDetails.getDesignation());
//             existingReport.setLandlineOrMobile(reportDetails.getLandlineOrMobile());
//             existingReport.setEmailId(reportDetails.getEmailId());
//             existingReport.setRemarks(reportDetails.getRemarks());
//             existingReport.setProductOrRequirements(reportDetails.getProductOrRequirements());
//             existingReport.setDivision(reportDetails.getDivision());
//             existingReport.setCompany(reportDetails.getCompany());
//             existingReport.setContent(reportDetails.getContent());
//             existingReport.setQuantity(reportDetails.getQuantity());
//             existingReport.setPoNumber(reportDetails.getPoNumber());
//             existingReport.setOrderDate(reportDetails.getOrderDate());
//             existingReport.setItem(reportDetails.getItem());
//             existingReport.setPartNumber(reportDetails.getPartNumber());
//             existingReport.setXmwPrice(reportDetails.getXmwPrice());
//             existingReport.setUnitTotalOrderValue(reportDetails.getUnitTotalOrderValue());
//             existingReport.setTotalPoValue(reportDetails.getTotalPoValue());
//             existingReport.setXmwInvoiceRef(reportDetails.getXmwInvoiceRef());
//             existingReport.setXmwInvoiceDate(reportDetails.getXmwInvoiceDate());
//             existingReport.setNre(reportDetails.getNre());
//             existingReport.setQuoteDate(reportDetails.getQuoteDate());
//             existingReport.setQuotationNumber(reportDetails.getQuotationNumber());
//             existingReport.setProductDescription(reportDetails.getProductDescription());
//             existingReport.setXmwValue(reportDetails.getXmwValue());
//             existingReport.setSlNo(reportDetails.getSlNo());
//             existingReport.setItemDescription(reportDetails.getItemDescription());
//             existingReport.setCompetitor(reportDetails.getCompetitor());
//             existingReport.setModelNumber(reportDetails.getModelNumber());
//             existingReport.setUnitPrice(reportDetails.getUnitPrice());
//             existingReport.setOriginalFileName(reportDetails.getOriginalFileName());
            
//             return reportRepository.save(existingReport);
//         } else {
//             throw new RuntimeException("Report not found with id " + id);
//         }
//     }

//     public void deleteReport(Long id) {
//         reportRepository.deleteById(id);
//     }

//     public List<Report> getReportsByType(String type) {
//         return reportRepository.findByType(type);
//     }

//     public List<Report> getReportsByTypeAndSubtype(String type, String subtype) {
//         return reportRepository.findByTypeAndSubtype(type, subtype);
//     }

//     public List<Report> getReportsByEmployeeId(String employeeId) {
//         return reportRepository.findBySubmittedBy(employeeId);
//     }
    
//     public List<Report> getReportsByEmployeeIdAndType(String employeeId, String type) {
//         return reportRepository.findBySubmittedByAndType(employeeId, type);
//     }
// }

package com.example.storemanagementbackend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.storemanagementbackend.model.Report;
import com.example.storemanagementbackend.repository.ReportRepository;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Optional<Report> getReportById(Long id) {
        return reportRepository.findById(id);
    }

    public Report createReport(Report report) {
        if (report.getDate() == null) {
            report.setDate(LocalDate.now());
        }
        if (report.getStatus() == null || report.getStatus().isEmpty()) {
            report.setStatus("submitted");
        }

        return reportRepository.save(report);
    }

    public Report updateReport(Long id, Report reportDetails) {
        Optional<Report> optionalReport = reportRepository.findById(id);
        if (optionalReport.isPresent()) {
            Report existingReport = optionalReport.get();
            existingReport.setType(reportDetails.getType());
            existingReport.setSubtype(reportDetails.getSubtype());
            existingReport.setTitle(reportDetails.getTitle());
            existingReport.setDate(reportDetails.getDate());
            existingReport.setStatus(reportDetails.getStatus());
            existingReport.setSubmittedBy(reportDetails.getSubmittedBy());
            existingReport.setApprovedBy(reportDetails.getApprovedBy());
            existingReport.setApprovedDate(reportDetails.getApprovedDate());
            existingReport.setAttachments(reportDetails.getAttachments());
            
            // Update all specific report fields
            existingReport.setCustomerName(reportDetails.getCustomerName());
            existingReport.setDesignation(reportDetails.getDesignation());
            existingReport.setLandlineOrMobile(reportDetails.getLandlineOrMobile());
            existingReport.setEmailId(reportDetails.getEmailId());
            existingReport.setRemarks(reportDetails.getRemarks());
            existingReport.setProductOrRequirements(reportDetails.getProductOrRequirements());
            existingReport.setDivision(reportDetails.getDivision());
            
            // CORRECTED: Call setOrganization() with reportDetails.getOrganization()
            existingReport.setOrganization(reportDetails.getOrganization());
            
            existingReport.setContent(reportDetails.getContent());
            existingReport.setQuantity(reportDetails.getQuantity());
            existingReport.setPoNumber(reportDetails.getPoNumber());
            existingReport.setOrderDate(reportDetails.getOrderDate());
            existingReport.setItem(reportDetails.getItem());
            existingReport.setPartNumber(reportDetails.getPartNumber());
            existingReport.setXmwPrice(reportDetails.getXmwPrice());
            existingReport.setUnitTotalOrderValue(reportDetails.getUnitTotalOrderValue());
            existingReport.setTotalPoValue(reportDetails.getTotalPoValue());
            existingReport.setXmwInvoiceRef(reportDetails.getXmwInvoiceRef());
            existingReport.setXmwInvoiceDate(reportDetails.getXmwInvoiceDate());
            existingReport.setNre(reportDetails.getNre());
            existingReport.setQuoteDate(reportDetails.getQuoteDate());
            existingReport.setQuotationNumber(reportDetails.getQuotationNumber());
            existingReport.setProductDescription(reportDetails.getProductDescription());
            existingReport.setXmwValue(reportDetails.getXmwValue());
            existingReport.setSlNo(reportDetails.getSlNo());
            existingReport.setItemDescription(reportDetails.getItemDescription());
            existingReport.setCompetitor(reportDetails.getCompetitor());
            existingReport.setModelNumber(reportDetails.getModelNumber());
            existingReport.setUnitPrice(reportDetails.getUnitPrice());
            existingReport.setOriginalFileName(reportDetails.getOriginalFileName());
            
            return reportRepository.save(existingReport);
        } else {
            throw new RuntimeException("Report not found with id " + id);
        }
    }

    public void deleteReport(Long id) {
        reportRepository.deleteById(id);
    }

    public List<Report> getReportsByType(String type) {
        return reportRepository.findByType(type);
    }

    public List<Report> getReportsByTypeAndSubtype(String type, String subtype) {
        return reportRepository.findByTypeAndSubtype(type, subtype);
    }

    public List<Report> getReportsByEmployeeId(String employeeId) {
        return reportRepository.findBySubmittedBy(employeeId);
    }
    
    public List<Report> getReportsByEmployeeIdAndType(String employeeId, String type) {
        return reportRepository.findBySubmittedByAndType(employeeId, type);
    }
}
