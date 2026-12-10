package com.studentclub.controller;

import com.studentclub.dto.EventForm;
import com.studentclub.entity.EventStatus;
import com.studentclub.service.EventService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/leader/events")
public class LeaderEventController {
    private final EventService eventService;

    public LeaderEventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public String list(Authentication authentication, Model model) {
        model.addAttribute("events", eventService.getLeaderEvents(authentication.getName()));
        return "leader/events/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("eventForm", new EventForm());
        model.addAttribute("statuses", EventStatus.values());
        model.addAttribute("editing", false);
        return "leader/events/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute EventForm eventForm, BindingResult bindingResult,
                         Authentication authentication, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", EventStatus.values());
            model.addAttribute("editing", false);
            return "leader/events/form";
        }
        eventService.createEvent(authentication.getName(), eventForm);
        redirectAttributes.addFlashAttribute("success", "Event created successfully.");
        return "redirect:/leader/events";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Authentication authentication, Model model) {
        model.addAttribute("eventForm", eventService.getFormForLeader(id, authentication.getName()));
        model.addAttribute("eventId", id);
        model.addAttribute("statuses", EventStatus.values());
        model.addAttribute("editing", true);
        return "leader/events/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @Valid @ModelAttribute EventForm eventForm,
                         BindingResult bindingResult, Authentication authentication, Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("eventId", id);
            model.addAttribute("statuses", EventStatus.values());
            model.addAttribute("editing", true);
            return "leader/events/form";
        }
        eventService.updateEvent(id, authentication.getName(), eventForm);
        redirectAttributes.addFlashAttribute("success", "Event updated successfully.");
        return "redirect:/leader/events";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        eventService.deleteEvent(id, authentication.getName());
        redirectAttributes.addFlashAttribute("success", "Event deleted.");
        return "redirect:/leader/events";
    }

    @GetMapping("/{id}/registrations")
    public String registrations(@PathVariable Long id, Authentication authentication, Model model) {
        model.addAttribute("event", eventService.getEvent(id));
        model.addAttribute("registrations", eventService.getEventRegistrations(id, authentication.getName()));
        return "leader/events/registrations";
    }
}
