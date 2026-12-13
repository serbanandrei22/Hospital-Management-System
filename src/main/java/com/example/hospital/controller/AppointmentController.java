package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.MedicalStaff;
import com.example.hospital.model.Nurse;
import com.example.hospital.model.Patient;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.DoctorService;
import com.example.hospital.service.NurseService;
import com.example.hospital.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DepartmentService departmentService;
    private final DoctorService doctorService;
    private final NurseService nurseService;

    public AppointmentController(AppointmentService appointmentService,
                                 PatientService patientService,
                                 DepartmentService departmentService,
                                 DoctorService doctorService,
                                 NurseService nurseService) {
        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.departmentService = departmentService;
        this.doctorService = doctorService;
        this.nurseService = nurseService;
    }

    @GetMapping
    public String listAppointments(@RequestParam(required = false) String status,
                                   @RequestParam(required = false) String departmentId,
                                   @RequestParam(required = false) String patientId,
                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
                                   @RequestParam(defaultValue = "admissionDate") String sortField,
                                   @RequestParam(defaultValue = "asc") String sortDir,
                                   @RequestParam(required = false) String sortField2,
                                   @RequestParam(defaultValue = "asc") String sortDir2,
                                   Model model) {
        model.addAttribute("appointments", appointmentService.searchAppointments(status, departmentId, patientId, dateFrom, dateTo, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("statuses", Appointment.AppointmentStatus.values());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("status", status);
        model.addAttribute("departmentId", departmentId);
        model.addAttribute("patientId", patientId);
        model.addAttribute("dateFrom", dateFrom);
        model.addAttribute("dateTo", dateTo);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "appointment/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("statuses", Appointment.AppointmentStatus.values());
        return "appointment/form";
    }

    @PostMapping
    public String createAppointment(@Valid @ModelAttribute("appointment") Appointment appointment,
                                    BindingResult bindingResult,
                                    Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", Appointment.AppointmentStatus.values());
            return "appointment/form";
        }
        try {
            appointmentService.saveAppointment(appointment);
            return "redirect:/appointment";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("statuses", Appointment.AppointmentStatus.values());
            return "appointment/form";
        }
    }

    @GetMapping("/{id}")
    public String showAppointmentDetails(@PathVariable String id, Model model) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) return "redirect:/appointment";

        Patient patient = patientService.getPatientById(appointment.getPatientId());
        Department department = departmentService.getDepartmentById(appointment.getDepartmentId());

        List<MedicalStaff> staffList = new ArrayList<>();
        List<String> addedKeys = new ArrayList<>();

        if (appointment.getMedicalStaff() != null) {
            for (String staffId : appointment.getMedicalStaff()) {
                Doctor doc = doctorService.getDoctorById(staffId);
                if (doc != null && !addedKeys.contains("DOC-" + doc.getId())) {
                    addedKeys.add("DOC-" + doc.getId());
                    staffList.add(doc);
                }

                Nurse nurse = nurseService.getNurseById(staffId);
                if (nurse != null && !addedKeys.contains("NURSE-" + nurse.getId())) {
                    addedKeys.add("NURSE-" + nurse.getId());
                    staffList.add(nurse);
                }
            }
        }

        for (Doctor doc : doctorService.getAllDoctors()) {
            if (!addedKeys.contains("DOC-" + doc.getId()) && doc.getAppointments() != null && doc.getAppointments().contains(id)) {
                addedKeys.add("DOC-" + doc.getId());
                staffList.add(doc);
            }
        }

        for (Nurse nurse : nurseService.getAllNurses()) {
            if (!addedKeys.contains("NURSE-" + nurse.getId()) && nurse.getAppointments() != null && nurse.getAppointments().contains(id)) {
                addedKeys.add("NURSE-" + nurse.getId());
                staffList.add(nurse);
            }
        }

        model.addAttribute("appointment", appointment);
        model.addAttribute("patient", patient);
        model.addAttribute("department", department);
        model.addAttribute("staffList", staffList);
        return "appointment/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) return "redirect:/appointment";
        model.addAttribute("appointment", appointment);
        model.addAttribute("statuses", Appointment.AppointmentStatus.values());
        return "appointment/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteAppointment(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            appointmentService.deleteAppointment(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/appointment";
    }
}