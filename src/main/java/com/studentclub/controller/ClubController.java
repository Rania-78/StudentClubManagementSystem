package com.studentclub.controller;

import com.studentclub.service.ClubService;
import com.studentclub.service.MembershipService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clubs")
public class ClubController {
    private final ClubService clubService;
    private final MembershipService membershipService;

    public ClubController(ClubService clubService, MembershipService membershipService) {
        this.clubService = clubService;
        this.membershipService = membershipService;
    }

    @GetMapping
    public String clubs(Model model) {
        model.addAttribute("clubs", clubService.getActiveClubs());
        return "clubs/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("club", clubService.getClub(id));
        return "clubs/details";
    }

    @PostMapping("/{id}/join")
    public String join(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            membershipService.requestMembership(authentication.getName(), id);
            redirectAttributes.addFlashAttribute("success", "Membership request submitted successfully.");
        } catch (IllegalStateException | IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/clubs/" + id;
    }
}
