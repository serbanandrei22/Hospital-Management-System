package com.example.hospital.controller;

import com.example.hospital.model.Room;
import com.example.hospital.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/room")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public String listRooms(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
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
        model.addAttribute("room", room);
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