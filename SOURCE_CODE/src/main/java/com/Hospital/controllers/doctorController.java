package com.Hospital.controllers;

//import com.Hospital.models.HealthRecord;
import com.Hospital.models.PrescriptionModel;
import com.Hospital.models.userModel;
import com.Hospital.repository.PrescriptionRepository;
import com.Hospital.services.appointmentService;
import com.Hospital.services.userService;
//import com.Hospital.repository.HealthRecordRepository;


import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctor")
public class doctorController {

    private final appointmentService appointmentService;
    private final PrescriptionRepository prescriptionRepository;
    private final userService userService;
    
//    private final HealthRecordRepository healthRecordRepository;


    public doctorController(appointmentService appointmentService,
            PrescriptionRepository prescriptionRepository,
            userService userService) {
//            HealthRecordRepository healthRecordRepository) {
this.appointmentService = appointmentService;
this.prescriptionRepository = prescriptionRepository;
this.userService = userService;
//this.healthRecordRepository = healthRecordRepository;
}


    // ================= DOCTOR APPOINTMENTS =================

    @GetMapping("/appointments")
    public String myAppointments(HttpSession session, Model model) {

        Integer doctorId = (Integer) session.getAttribute("userId");

        if (doctorId == null) {
            return "redirect:/login";
        }

        // ONLY admin-assigned appointments
        model.addAttribute(
                "appointments",
                appointmentService.getByDoctorIdAndStatus(doctorId, "ASSIGNED")
        );

        return "doctor-appointments";
    }

    // ================= PRESCRIPTION PAGE =================
    
    @GetMapping("/prescription")
    public String prescriptionPage(Model model) {

        List<userModel> patients = userService.getUsersByRole("PATIENT");
        model.addAttribute("patients", patients);

        return "doctor-prescription";
    }

    // ================= SAVE PRESCRIPTION =================

//    @PostMapping("/prescription/save")
//    public String savePrescription(
//            @RequestParam String patientName,
//            @RequestParam String medicine,
//            @RequestParam String instructions,
//            HttpSession session,
//            RedirectAttributes redirectAttributes) {
//
//        String doctorUsername = (String) session.getAttribute("username");
//
//        if (doctorUsername == null) {
//            return "redirect:/login";
//        }
//
//        PrescriptionModel prescription = new PrescriptionModel();
//        prescription.setPatientName(patientName);
//        prescription.setMedicine(medicine);
//        prescription.setInstructions(instructions);
//        prescription.setDoctorUsername(doctorUsername);
//
//        prescriptionRepository.save(prescription);
//
//        redirectAttributes.addFlashAttribute("success", true);
//        return "redirect:/prescription";
//    }
    
    
    @PostMapping("/prescription/save")
    public String savePrescription(
            @RequestParam String patientName,
            @RequestParam String medicine,
            @RequestParam String instructions,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        String doctorUsername = (String) session.getAttribute("username");

        PrescriptionModel prescription = new PrescriptionModel();
        prescription.setPatientName(patientName);
        prescription.setMedicine(medicine);
        prescription.setInstructions(instructions);
        prescription.setDoctorUsername(doctorUsername);

        prescriptionRepository.save(prescription);

        redirectAttributes.addFlashAttribute("success", true);
        return "redirect:/doctor/prescription";
    }

    
   
    // ================= VIEW PRESCRIPTIONS =================

//    @GetMapping("/prescriptions")
//    public String viewPrescriptions(HttpSession session, Model model) {
//
//        String doctorUsername = (String) session.getAttribute("username");
//
//        if (doctorUsername == null) {
//            return "redirect:/login";
//        }
//
//        List<PrescriptionModel> prescriptions =
//                prescriptionRepository.findByDoctorUsername(doctorUsername);
//
//        model.addAttribute("prescriptions", prescriptions);
//
//        return "doctor-view-prescriptions";
//    }
    
    
    /* ---------------- PRESCRIPTION HISTORY ---------------- */
    @GetMapping("/prescriptions")
    public String prescriptionHistory(HttpSession session, Model model) {

        String doctorUsername = (String) session.getAttribute("username");

        List<PrescriptionModel> prescriptions =
                prescriptionRepository.findByDoctorUsernameOrderByCreatedAtDesc(doctorUsername);

        model.addAttribute("prescriptions", prescriptions);
        return "doctor-view-prescription";
    }
   
// // ================= ADD HEALTH RECORD PAGE =================
//
//    @GetMapping("/healthdata")
//    public String addHealthDataPage(HttpSession session, Model model) {
//
//        Integer doctorId = (Integer) session.getAttribute("userId");
//        if (doctorId == null) {
//            return "redirect:/login";
//        }
//
//        // ONLY admin-assigned patients
//        model.addAttribute(
//            "assignedPatients",
//            appointmentService.getAssignedPatientsByDoctorId(doctorId)
//        );
//
//        return "add-healthdata";
//    }
//
// // ================= SAVE HEALTH RECORD =================
//    @PostMapping("/healthdata/save")
//    public String saveHealthData(
//            @RequestParam(required = false) Integer patientId,
//            @RequestParam Integer heartRate,
//            @RequestParam String bloodPressure,
//            @RequestParam Integer glucoseLevel,
//            HttpSession session,
//            RedirectAttributes redirectAttributes) {
//
//        String doctorUsername = (String) session.getAttribute("username");
//        if (doctorUsername == null) return "redirect:/login";
//
//        // Server-side validation
//        if (patientId == null) {
//            redirectAttributes.addFlashAttribute("error", "Please select a patient");
//            return "redirect:/doctor/healthdata";
//        }
//
//        userModel patient = userService.getById(patientId);
//        if (patient == null) {
//            redirectAttributes.addFlashAttribute("error", "Invalid patient selected");
//            return "redirect:/doctor/healthdata";
//        }
//
//        HealthRecord record = new HealthRecord();
//        record.setPatientId(patientId);
//        record.setPatientName(patient.getName());
//        record.setDoctorUsername(doctorUsername);
//        record.setHeartRate(heartRate);
//        record.setBloodPressure(bloodPressure);
//        record.setGlucoseLevel(glucoseLevel);
//
//        // Hash for data integrity
//        String raw = patientId + "|" + heartRate + "|" + bloodPressure + "|" + glucoseLevel + "|" + doctorUsername;
//        record.setDataHash(org.apache.commons.codec.digest.DigestUtils.sha256Hex(raw));
//
//        // Safe save
//        try {
//            healthRecordRepository.save(record);
//            redirectAttributes.addFlashAttribute("success", "Health data saved successfully");
//        } catch (Exception e) {
//            redirectAttributes.addFlashAttribute("error", "Failed to save health data: " + e.getMessage());
//        }
//
//        return "redirect:/doctor/healthdata";
//    }


}
