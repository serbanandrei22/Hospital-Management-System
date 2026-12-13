package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Department;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.Hospital;
import com.example.hospital.model.Nurse;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.DoctorService;
import com.example.hospital.service.HospitalService;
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
@RequestMapping("/department")
public class DepartmentController {
    private final DepartmentService departmentService;
    private final HospitalService hospitalService;
    private final AppointmentService appointmentService;
    private final DoctorService doctorService;
    private final NurseService nurseService;

    public DepartmentController(DepartmentService departmentService,
                                HospitalService hospitalService,
                                AppointmentService appointmentService,
                                DoctorService doctorService,
                                NurseService nurseService) {
        this.departmentService = departmentService;
        this.hospitalService = hospitalService;
        this.appointmentService = appointmentService;
        this.doctorService = doctorService;
        this.nurseService = nurseService;
    }

    @GetMapping
    public String listDepartments(@RequestParam(required = false) String name,
                                  @RequestParam(required = false) String hospitalId,
                                  @RequestParam(defaultValue = "name") String sortField,
                                  @RequestParam(defaultValue = "asc") String sortDir,
                                  @RequestParam(required = false) String sortField2,
                                  @RequestParam(defaultValue = "asc") String sortDir2,
                                  Model model) {
        model.addAttribute("departments", departmentService.searchDepartments(name, hospitalId, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("hospitals", hospitalService.getAllHospital());
        model.addAttribute("name", name);
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "department/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("department", new Department());
        return "department/form";
    }

    @PostMapping
    public String createDepartment(@Valid @ModelAttribute("department") Department department,
                                   BindingResult bindingResult,
                                   Model model) {
        if (bindingResult.hasErrors()) {
            return "department/form";
        }
        try {
            departmentService.saveDepartment(department);
            return "redirect:/department";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "department/form";
        }
    }

    @GetMapping("/{id}")
    public String showDepartmentDetails(@PathVariable String id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        if (department == null) return "redirect:/department";

        Hospital hospital = hospitalService.getHospitalById(department.getHospitalId());

        List<Appointment> deptAppointments = new ArrayList<>();
        for (Appointment app : appointmentService.getAllAppointments()) {
            if (id.equals(app.getDepartmentId())) {
                deptAppointments.add(app);
            }
        }

        List<Doctor> deptDoctors = new ArrayList<>();
        for (Doctor d : doctorService.getAllDoctors()) {
            if (id.equals(d.getDepartmentId())) {
                deptDoctors.add(d);
            }
        }

        List<Nurse> deptNurses = new ArrayList<>();
        for (Nurse n : nurseService.getAllNurses()) {
            if (id.equals(n.getDepartmentId())) {
                deptNurses.add(n);
            }
        }

        model.addAttribute("department", department);
        model.addAttribute("hospital", hospital);
        model.addAttribute("appointments", deptAppointments);
        model.addAttribute("doctors", deptDoctors);
        model.addAttribute("nurses", deptNurses);
        return "department/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        if (department == null) return "redirect:/department";
        model.addAttribute("department", department);
        return "department/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteDepartment(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            departmentService.deleteDepartment(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/department";
    }
}