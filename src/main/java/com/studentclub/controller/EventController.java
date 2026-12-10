package com.studentclub.controller;

import com.studentclub.service.EventService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public String events(Authentication authentication, Model model) {
        model.addAttribute("events", eventService.getOpenEvents());
        try {
            model.addAttribute("registrations", eventService.getStudentRegistrations(authentication.getName()));
        } catch (RuntimeException ex) {
            model.addAttribute("registrations", java.util.List.of());
        }
        return "events/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getEvent(id));
        return "events/details";
    }

    @PostMapping("/{id}/register")
    public String register(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            eventService.register(authentication.getName(), id);
            redirectAttributes.addFlashAttribute("success", "You are registered for the event.");
        } catch (IllegalStateException | IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/events/" + id;
    }
}
