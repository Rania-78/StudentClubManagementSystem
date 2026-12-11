package com.studentclub.functional;

import com.studentclub.entity.Club;
import com.studentclub.entity.ClubStatus;
import com.studentclub.entity.Role;
import com.studentclub.entity.User;
import com.studentclub.entity.UserStatus;
import com.studentclub.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MembershipWorkflowFunctionalTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private UserRepository userRepository;
    @Autowired private ClubRepository clubRepository;
    @Autowired private MembershipRepository membershipRepository;
    @Autowired private EventRepository eventRepository;
    @Autowired private EventRegistrationRepository registrationRepository;

    private Club club;

    @BeforeEach
    void setup() {
        registrationRepository.deleteAll();
        eventRepository.deleteAll();
        membershipRepository.deleteAll();
        clubRepository.deleteAll();
        userRepository.deleteAll();

        User student = new User();
        student.setFullName("Functional Test Student");
        student.setEmail("flow@student.test");
        student.setPassword("not-used-by-mock-user");
        student.setRole(Role.STUDENT);
        student.setStatus(UserStatus.ACTIVE);
        userRepository.save(student);

        club = new Club();
        club.setClubName("Functional Test Club");
        club.setDescription("Club used by the automated functional test.");
        club.setCategory("Testing");
        club.setStatus(ClubStatus.ACTIVE);
        clubRepository.save(club);
    }

    @Test
    void studentCanSubmitMembershipRequest() throws Exception {
        mockMvc.perform(post("/clubs/{id}/join", club.getId())
                .with(user("flow@student.test").roles("STUDENT"))
                .with(csrf()))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/clubs/" + club.getId()));

        User student = userRepository.findByEmail("flow@student.test").orElseThrow();
        assertThat(membershipRepository.existsByStudent_IdAndClub_Id(student.getId(), club.getId())).isTrue();
    }
}
