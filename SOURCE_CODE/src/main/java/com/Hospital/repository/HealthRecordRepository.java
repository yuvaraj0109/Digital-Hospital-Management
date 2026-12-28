//package com.Hospital.repository;
//
//import com.Hospital.models.HealthRecord;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface HealthRecordRepository extends JpaRepository<HealthRecord, Long> {
//
//    // ================= DOCTOR ACCESS =================
//    List<HealthRecord> findByDoctorUsername(String doctorUsername);
//
//    // ================= PATIENT ACCESS =================
//    List<HealthRecord> findByPatientId(Integer patientId);
//
//    // ================= INTEGRITY / AUDIT =================
//    HealthRecord findByIdAndDataHash(Long id, String dataHash);
//}
