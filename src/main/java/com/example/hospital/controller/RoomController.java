package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Hospital;
import com.example.hospital.model.Room;
import com.example.hospital.service.AppointmentService;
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
@RequestMapping("/room")
public class RoomController {
    private final RoomService roomService;
    private final HospitalService hospitalService;
    private final AppointmentService appointmentService;

    public RoomController(RoomService roomService, HospitalService hospitalService, AppointmentService appointmentService) {
        this.roomService = roomService;
        this.hospitalService = hospitalService;
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public String listRooms(@RequestParam(required = false) String number,
                            @RequestParam(required = false) String status,
                            @RequestParam(required = false) String hospitalId,
                            @RequestParam(required = false) Double minCapacity,
                            @RequestParam(defaultValue = "number") String sortField,
                            @RequestParam(defaultValue = "asc") String sortDir,
                            @RequestParam(required = false) String sortField2,
                            @RequestParam(defaultValue = "asc") String sortDir2,
                            Model model) {
        model.addAttribute("rooms", roomService.searchRooms(number, status, hospitalId, minCapacity, sortField, sortDir, sortField2, sortDir2));
        model.addAttribute("statuses", Room.RoomStatus.values());
        model.addAttribute("hospitals", hospitalService.getAllHospital());
        model.addAttribute("number", number);
        model.addAttribute("status", status);
        model.addAttribute("hospitalId", hospitalId);
        model.addAttribute("minCapacity", minCapacity);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("sortField2", sortField2);
        model.addAttribute("sortDir2", sortDir2);
        return "room/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("room", new Room());
        model.addAttribute("statuses", Room.RoomStatus.values());
        return "room/form";
    }

    @GetMapping("/{id}")
    public String showRoomDetails(@PathVariable String id, Model model) {
        Room room = roomService.getRoomById(id);
        if (room == null) return "redirect:/room";

        Hospital hospital = hospitalService.getHospitalById(room.getHospitalId());

        List<Appointment> roomAppointments = new ArrayList<>();
        if (room.getAppointments() != null) {
            for (String appId : room.getAppointments()) {
                Appointment app = appointmentService.getAppointmentById(appId);
                if (app != null) {
                    roomAppointments.add(app);
                }
            }
        }

        model.addAttribute("room", room);
        model.addAttribute("hospital", hospital);
        model.addAttribute("appointments", roomAppointments);
        return "room/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Room room = roomService.getRoomById(id);
        if (room == null) return "redirect:/room";
        model.addAttribute("room", room);
        model.addAttribute("statuses", Room.RoomStatus.values());
        return "room/form";
    }

    @PostMapping
    public String createRoom(@Valid @ModelAttribute("room") Room room,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", Room.RoomStatus.values());
            return "room/form";
        }
        try {
            roomService.saveRoom(room);
            return "redirect:/room";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("statuses", Room.RoomStatus.values());
            return "room/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteRoom(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            roomService.deleteRoom(id);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/room";
    }
}