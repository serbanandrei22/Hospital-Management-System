package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Doctor;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
    private final DoctorService doctorService;
    private final DepartmentService departmentService;
    private final AppointmentService appointmentService;

    public DoctorController(DoctorService doctorService, DepartmentService departmentService, AppointmentService appointmentService) {
        this.doctorService = doctorService;
        this.departmentService = departmentService;
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public String listDoctors(@RequestParam(required = false) String name,
                              @RequestParam(required = false) String licenseNumber,
                              @RequestParam(required = false) String departmentId,
                              @RequestParam(defaultValue = "name") String sortField,
                              @RequestParam(defaultValue = "asc") String sortDir,
                              @RequestParam(required = false) String sortField2,
                              @RequestParam(defaultValue = "asc") String sortDir2,
                              Model model) {
        model.addAttribute("doctors", doctorService.searchDoctors(name, licenseNumber, departmentId, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("name", name);
        model.addAttribute("licenseNumber", licenseNumber);
        model.addAttribute("departmentId", departmentId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "doctor/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor/form";
    }

    @PostMapping
    public String createDoctor(@Valid @ModelAttribute("doctor") Doctor doctor,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return "doctor/form";
        }
        try {
            doctorService.saveDoctor(doctor);
            return "redirect:/doctor";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "doctor/form";
        }
    }

    @GetMapping("/{id}")
    public String showDoctorDetails(@PathVariable String id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) return "redirect:/doctor";

        Department department = departmentService.getDepartmentById(doctor.getDepartmentId());

        List<Appointment> doctorAppointments = new ArrayList<>();
        for (Appointment app : appointmentService.getAllAppointments()) {
            if ((app.getMedicalStaff() != null && app.getMedicalStaff().contains(id)) ||
                    (doctor.getAppointments() != null && doctor.getAppointments().contains(app.getId()))) {
                doctorAppointments.add(app);
            }
        }

        model.addAttribute("doctor", doctor);
        model.addAttribute("department", department);
        model.addAttribute("appointments", doctorAppointments);
        return "doctor/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor == null) return "redirect:/doctor";
        model.addAttribute("doctor", doctor);
        return "doctor/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteDoctor(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            doctorService.deleteDoctor(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/doctor";
    }
}