package com.Hospital.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Hospital.models.PrescriptionModel;
import com.Hospital.repository.PrescriptionRepository;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    // SAVE PRESCRIPTION
    public void savePrescription(PrescriptionModel prescription) {
        prescriptionRepository.save(prescription);
    }

    // GET PRESCRIPTIONS BY DOCTOR
    public List<PrescriptionModel> getPrescriptionsByDoctorUsername(String doctorUsername) {
        return prescriptionRepository.findByDoctorUsername(doctorUsername);
    }

    // GET PRESCRIPTIONS BY PATIENT
    public List<PrescriptionModel> getPrescriptionsByPatientName(String patientName) {
        return prescriptionRepository.findByPatientName(patientName);
    }

    // GET PRESCRIPTION BY APPOINTMENT ID
    public PrescriptionModel getPrescriptionByAppointmentId(int appointmentId) {
        return prescriptionRepository.findByAppointmentId(appointmentId);
    }
}
