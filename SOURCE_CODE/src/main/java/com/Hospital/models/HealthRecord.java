//package com.Hospital.models;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "health_records")
//public class HealthRecord {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // ================= PATIENT INFO =================
//    @Column(nullable = false)
//    private Integer patientId;
//
//    @Column(nullable = false)
//    private String patientName;
//
//    // ================= DOCTOR INFO =================
//    @Column(nullable = false)
//    private String doctorUsername;
//
//    // ================= HEALTH DATA =================
//    @Column(nullable = false)
//    private Integer heartRate;
//
//    @Column(nullable = false)
//    private String bloodPressure;
//
//    @Column(nullable = false)
//    private Integer glucoseLevel;
//
//    // ================= DATA INTEGRITY =================
//    @Column(nullable = false, length = 64)
//    private String dataHash;
//
//    // ================= TIMESTAMP =================
//    @Column(nullable = false)
//    private LocalDateTime createdAt;
//
//    // ================= CONSTRUCTOR =================
//    @PrePersist
//    protected void onCreate() {
//        this.createdAt = LocalDateTime.now();
//    }
//
//    // ================= GETTERS & SETTERS =================
//
//    public Long getId() {
//        return id;
//    }
//
//    public Integer getPatientId() {
//        return patientId;
//    }
//
//    public void setPatientId(Integer patientId) {
//        this.patientId = patientId;
//    }
//
//    public String getPatientName() {
//        return patientName;
//    }
//
//    public void setPatientName(String patientName) {
//        this.patientName = patientName;
//    }
//
//    public String getDoctorUsername() {
//        return doctorUsername;
//    }
//
//    public void setDoctorUsername(String doctorUsername) {
//        this.doctorUsername = doctorUsername;
//    }
//
//    public Integer getHeartRate() {
//        return heartRate;
//    }
//
//    public void setHeartRate(Integer heartRate) {
//        this.heartRate = heartRate;
//    }
//
//    public String getBloodPressure() {
//        return bloodPressure;
//    }
//
//    public void setBloodPressure(String bloodPressure) {
//        this.bloodPressure = bloodPressure;
//    }
//
//    public Integer getGlucoseLevel() {
//        return glucoseLevel;
//    }
//
//    public void setGlucoseLevel(Integer glucoseLevel) {
//        this.glucoseLevel = glucoseLevel;
//    }
//
//    public String getDataHash() {
//        return dataHash;
//    }
//
//    public void setDataHash(String dataHash) {
//        this.dataHash = dataHash;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//}
