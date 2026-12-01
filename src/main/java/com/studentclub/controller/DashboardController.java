package com.studentclub.controller;

import com.studentclub.entity.MembershipStatus;
import com.studentclub.entity.User;
import com.studentclub.repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final UserRepository userRepository;
    private final ClubRepository clubRepository;
    private final MembershipRepository membershipRepository;
    private final EventRepository eventRepository;
    private final EventRegistrationRepository registrationRepository;

    public DashboardController(UserRepository userRepository, ClubRepository clubRepository,
                               MembershipRepository membershipRepository, EventRepository eventRepository,
                               EventRegistrationRepository registrationRepository) {
        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
        this.membershipRepository = membershipRepository;
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userRepository.findByEmail(authentication.getName()).orElseThrow();
        model.addAttribute("currentUser", user);
        model.addAttribute("clubCount", clubRepository.count());
        model.addAttribute("eventCount", eventRepository.count());
        model.addAttribute("approvedMemberships", membershipRepository.countByMembershipStatus(MembershipStatus.APPROVED));
        model.addAttribute("registrationCount", registrationRepository.count());
        model.addAttribute("userCount", userRepository.count());
        return "dashboard";
    }
}
