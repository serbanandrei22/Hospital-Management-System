package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Nurse;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.NurseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/nurse")
public class NurseController {
    private final NurseService nurseService;
    private final DepartmentService departmentService;
    private final AppointmentService appointmentService;

    public NurseController(NurseService nurseService, DepartmentService departmentService, AppointmentService appointmentService) {
        this.nurseService = nurseService;
        this.departmentService = departmentService;
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public String listNurses(@RequestParam(required = false) String name,
                             @RequestParam(required = false) String qualificationLevel,
                             @RequestParam(required = false) String departmentId,
                             @RequestParam(defaultValue = "name") String sortField,
                             @RequestParam(defaultValue = "asc") String sortDir,
                             @RequestParam(required = false) String sortField2,
                             @RequestParam(defaultValue = "asc") String sortDir2,
                             Model model) {
        model.addAttribute("nurses", nurseService.searchNurses(name, qualificationLevel, departmentId, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("statuses", Nurse.QualificationLevel.values());
        model.addAttribute("qualificationLevels", Nurse.QualificationLevel.values());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("name", name);
        model.addAttribute("qualificationLevel", qualificationLevel);
        model.addAttribute("departmentId", departmentId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "nurse/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("nurse", new Nurse());
        model.addAttribute("statuses", Nurse.QualificationLevel.values());
        return "nurse/form";
    }

    @PostMapping
    public String createNurse(@Valid @ModelAttribute("nurse") Nurse nurse,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", Nurse.QualificationLevel.values());
            return "nurse/form";
        }
        try {
            nurseService.saveNurse(nurse);
            return "redirect:/nurse";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("statuses", Nurse.QualificationLevel.values());
            return "nurse/form";
        }
    }

    @GetMapping("/{id}")
    public String showNurseDetails(@PathVariable String id, Model model) {
        Nurse nurse = nurseService.getNurseById(id);
        if (nurse == null) return "redirect:/nurse";

        Department department = departmentService.getDepartmentById(nurse.getDepartmentId());

        List<Appointment> nurseAppointments = new ArrayList<>();
        for (Appointment app : appointmentService.getAllAppointments()) {
            if ((app.getMedicalStaff() != null && app.getMedicalStaff().contains(id)) ||
                    (nurse.getAppointments() != null && nurse.getAppointments().contains(app.getId()))) {
                nurseAppointments.add(app);
            }
        }

        model.addAttribute("nurse", nurse);
        model.addAttribute("department", department);
        model.addAttribute("appointments", nurseAppointments);
        return "nurse/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Nurse nurse = nurseService.getNurseById(id);
        if (nurse == null) return "redirect:/nurse";
        model.addAttribute("nurse", nurse);
        model.addAttribute("statuses", Nurse.QualificationLevel.values());
        return "nurse/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteNurse(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            nurseService.deleteNurse(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/nurse";
    }
}