package com.example.hospital.controller;

import com.example.hospital.config.StorageContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StorageController {

    @GetMapping("/select-storage")
    public String showStoragePage(HttpSession session, Model model) {
        Object current = session.getAttribute(StorageContext.SESSION_KEY);
        model.addAttribute("currentMode", current != null ? current.toString() : "none");
        return "select-storage";
    }

    @PostMapping("/select-storage")
    public String selectStorage(@RequestParam("mode") String mode, HttpSession session) {
        session.setAttribute(StorageContext.SESSION_KEY, mode);
        return "redirect:/patient";
    }
}