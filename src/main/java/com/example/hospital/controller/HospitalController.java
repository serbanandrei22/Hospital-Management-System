package com.example.hospital.controller;

import com.example.hospital.model.Department;
import com.example.hospital.model.Hospital;
import com.example.hospital.model.Room;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.HospitalService;
import com.example.hospital.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/hospital")
public class HospitalController {
    private final HospitalService hospitalService;
    private final DepartmentService departmentService;
    private final RoomService roomService;

    public HospitalController(HospitalService hospitalService, DepartmentService departmentService, RoomService roomService) {
        this.hospitalService = hospitalService;
        this.departmentService = departmentService;
        this.roomService = roomService;
    }

    @GetMapping
    public String listHospitals(@RequestParam(required = false) String name,
                                @RequestParam(required = false) String city,
                                @RequestParam(required = false) String emergencyHotline,
                                @RequestParam(defaultValue = "name") String sortField,
                                @RequestParam(defaultValue = "asc") String sortDir,
                                @RequestParam(required = false) String sortField2,
                                @RequestParam(defaultValue = "asc") String sortDir2,
                                Model model) {
        model.addAttribute("hospitals", hospitalService.searchHospitals(name, city, emergencyHotline, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("name", name);
        model.addAttribute("city", city);
        model.addAttribute("emergencyHotline", emergencyHotline);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "hospital/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("hospital", new Hospital());
        return "hospital/form";
    }

    @PostMapping
    public String createHospital(@Valid @ModelAttribute("hospital") Hospital hospital,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "hospital/form";
        }
        try {
            hospitalService.saveHospital(hospital);
            return "redirect:/hospital";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "hospital/form";
        }
    }

    @GetMapping("/{id}")
    public String showHospitalDetails(@PathVariable String id, Model model) {
        Hospital hospital = hospitalService.getHospitalById(id);
        if (hospital == null) return "redirect:/hospital";

        List<Department> hospitalDepartments = new ArrayList<>();
        for (Department d : departmentService.getAllDepartments()) {
            if (id.equals(d.getHospitalId()) ||
                    (hospital.getDepartments() != null && hospital.getDepartments().contains(d.getId()))) {
                hospitalDepartments.add(d);
            }
        }

        List<Room> hospitalRooms = new ArrayList<>();
        for (Room r : roomService.getAllRooms()) {
            if (id.equals(r.getHospitalId()) ||
                    (hospital.getRooms() != null && hospital.getRooms().contains(r.getId()))) {
                hospitalRooms.add(r);
            }
        }

        model.addAttribute("hospital", hospital);
        model.addAttribute("departments", hospitalDepartments);
        model.addAttribute("rooms", hospitalRooms);
        return "hospital/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Hospital hospital = hospitalService.getHospitalById(id);
        if (hospital == null) return "redirect:/hospital";
        model.addAttribute("hospital", hospital);
        return "hospital/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteHospital(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            hospitalService.deleteHospital(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/hospital";
    }
}