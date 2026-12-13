package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Patient;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/patient")
public class PatientController {
    private final PatientService patientService;
    private final AppointmentService appointmentService;

    public PatientController(PatientService patientService, AppointmentService appointmentService) {
        this.patientService = patientService;
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public String listPatients(@RequestParam(required = false) String name,
                               @RequestParam(required = false) String email,
                               @RequestParam(required = false) String phoneNumber,
                               @RequestParam(defaultValue = "name") String sortField,
                               @RequestParam(defaultValue = "asc") String sortDir,
                               @RequestParam(required = false) String sortField2,
                               @RequestParam(defaultValue = "asc") String sortDir2,
                               Model model) {
        model.addAttribute("patients", patientService.searchPatients(name, email, phoneNumber, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("allAppointments", appointmentService.getAllAppointments());
        model.addAttribute("name", name);
        model.addAttribute("email", email);
        model.addAttribute("phoneNumber", phoneNumber);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "patient/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient/form";
    }

    @PostMapping
    public String createPatient(@Valid @ModelAttribute("patient") Patient patient,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "patient/form";
        }
        try {
            patientService.savePatient(patient);
            return "redirect:/patient";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "patient/form";
        }
    }

    @GetMapping("/{id}")
    public String showPatientDetails(@PathVariable String id, Model model) {
        Patient patient = patientService.getPatientById(id);
        if (patient == null) return "redirect:/patient";

        List<Appointment> patientAppointments = new ArrayList<>();
        for (Appointment app : appointmentService.getAllAppointments()) {
            if (id.equals(app.getPatientId()) ||
                    (patient.getAppointments() != null && patient.getAppointments().contains(app.getId()))) {
                patientAppointments.add(app);
            }
        }

        model.addAttribute("patient", patient);
        model.addAttribute("appointments", patientAppointments);
        return "patient/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Patient patient = patientService.getPatientById(id);
        if (patient == null) return "redirect:/patient";
        model.addAttribute("patient", patient);
        return "patient/form";
    }

    @PostMapping("/{id}/delete")
    public String deletePatient(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            patientService.deletePatient(id);
            redirectAttributes.addFlashAttribute("successMessage", "Pacientul a fost sters cu succes!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/patient";
    }
}