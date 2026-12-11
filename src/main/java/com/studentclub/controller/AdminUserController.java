package com.studentclub.controller;

import com.studentclub.service.AdminService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {
    private final AdminService adminService;

    public AdminUserController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public String users(Model model) {
        model.addAttribute("users", adminService.getUsers());
        return "admin/users/list";
    }

    @PostMapping("/{id}/toggle-status")
    public String toggle(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            adminService.toggleUserStatus(id, authentication.getName());
            redirectAttributes.addFlashAttribute("success", "User status updated.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin/users";
    }
}
