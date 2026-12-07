package com.studentclub.controller;

import com.studentclub.service.MembershipService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/leader/memberships")
public class LeaderMembershipController {
    private final MembershipService membershipService;

    public LeaderMembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @GetMapping
    public String requests(Authentication authentication, Model model) {
        model.addAttribute("requests", membershipService.getLeaderRequests(authentication.getName()));
        try {
            model.addAttribute("members", membershipService.getLeaderMembers(authentication.getName()));
        } catch (IllegalStateException ex) {
            model.addAttribute("members", java.util.List.of());
            model.addAttribute("error", ex.getMessage());
        }
        return "leader/memberships";
    }

    @PostMapping("/{id}/approve")
    public String approve(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            membershipService.approve(id, authentication.getName());
            redirectAttributes.addFlashAttribute("success", "Membership approved.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/leader/memberships";
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            membershipService.reject(id, authentication.getName());
            redirectAttributes.addFlashAttribute("success", "Membership rejected.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/leader/memberships";
    }
}
