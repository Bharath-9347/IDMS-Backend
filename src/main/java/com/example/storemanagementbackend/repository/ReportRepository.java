// // package com.example.storemanagementbackend.repository;

// // import java.util.List;

// // import org.springframework.data.jpa.repository.JpaRepository;
// // import org.springframework.stereotype.Repository;

// // import com.example.storemanagementbackend.model.Report;

// // @Repository
// // public interface ReportRepository extends JpaRepository<Report, Long> {
// //     // Custom query methods (Spring Data JPA automatically implements these)
// //     List<Report> findByType(String type);

// //     List<Report> findByTypeAndSubtype(String type, String subtype);

// //     List<Report> findBySubmittedBy(String submittedBy);
// // }

// package com.example.storemanagementbackend.repository;

// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import com.example.storemanagementbackend.model.Report;

// @Repository
// public interface ReportRepository extends JpaRepository<Report, Long> {
//     // Custom query methods (Spring Data JPA automatically implements these)
//     List<Report> findByType(String type);

//     List<Report> findByTypeAndSubtype(String type, String subtype);

//     List<Report> findBySubmittedBy(String submittedBy);
    
//     // This is useful for your frontend's filter by type and subtype
//     List<Report> findBySubmittedByAndType(String submittedBy, String type);
    
//     // Add this if you need to filter by both employee and subtype
//     List<Report> findBySubmittedByAndTypeAndSubtype(String submittedBy, String type, String subtype);
// }


package com.example.storemanagementbackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.storemanagementbackend.model.Report;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    // Custom query methods (Spring Data JPA automatically implements these)
    List<Report> findByType(String type);

    List<Report> findByTypeAndSubtype(String type, String subtype);

    List<Report> findBySubmittedBy(String submittedBy);
    
    // New methods to support frontend filtering
    List<Report> findBySubmittedByAndType(String submittedBy, String type);
    
    List<Report> findBySubmittedByAndTypeAndSubtype(String submittedBy, String type, String subtype);
}