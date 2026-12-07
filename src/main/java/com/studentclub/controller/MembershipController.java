package com.studentclub.controller;

import com.studentclub.service.MembershipService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MembershipController {
    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @GetMapping("/my-memberships")
    public String myMemberships(Authentication authentication, Model model) {
        model.addAttribute("memberships", membershipService.getStudentMemberships(authentication.getName()));
        return "memberships/my";
    }
}
