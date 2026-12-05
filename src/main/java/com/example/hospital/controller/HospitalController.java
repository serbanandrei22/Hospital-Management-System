package com.example.hospital.controller;

import com.example.hospital.model.Hospital;
import com.example.hospital.service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/hospital")
public class HospitalController {
    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @GetMapping
    public String listHospitals(Model model) {
        model.addAttribute("hospitals", hospitalService.getAllHospital());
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
        model.addAttribute("hospital", hospital);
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