package com.studentclub.controller;

import com.studentclub.dto.ClubForm;
import com.studentclub.entity.ClubStatus;
import com.studentclub.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/clubs")
public class AdminClubController {
    private final AdminService adminService;

    public AdminClubController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clubs", adminService.getClubs());
        return "admin/clubs/list";
    }

    @GetMapping("/new")
    public String newClub(Model model) {
        prepareForm(model, new ClubForm(), false, null);
        return "admin/clubs/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute ClubForm clubForm, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, clubForm, false, null);
            return "admin/clubs/form";
        }
        adminService.createClub(clubForm);
        redirectAttributes.addFlashAttribute("success", "Club created successfully.");
        return "redirect:/admin/clubs";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        prepareForm(model, adminService.getClubForm(id), true, id);
        return "admin/clubs/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @Valid @ModelAttribute ClubForm clubForm,
                         BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, clubForm, true, id);
            return "admin/clubs/form";
        }
        adminService.updateClub(id, clubForm);
        redirectAttributes.addFlashAttribute("success", "Club updated successfully.");
        return "redirect:/admin/clubs";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        adminService.deleteClub(id);
        redirectAttributes.addFlashAttribute("success", "Club deleted.");
        return "redirect:/admin/clubs";
    }

    private void prepareForm(Model model, ClubForm form, boolean editing, Long id) {
        model.addAttribute("clubForm", form);
        model.addAttribute("editing", editing);
        model.addAttribute("clubId", id);
        model.addAttribute("statuses", ClubStatus.values());
        model.addAttribute("leaders", adminService.getAvailableLeaders());
    }
}
