package com.example.hospital.controller;

import com.example.hospital.config.StorageContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final StorageContext storageContext;

    public HomeController(StorageContext storageContext) {
        this.storageContext = storageContext;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("activeProfile", storageContext.getCurrentMode());
        return "home";
    }
}