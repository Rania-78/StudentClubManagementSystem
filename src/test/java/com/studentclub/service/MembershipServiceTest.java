package com.studentclub.service;

import com.studentclub.entity.*;
import com.studentclub.repository.ClubRepository;
import com.studentclub.repository.MembershipRepository;
import com.studentclub.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class MembershipServiceTest {
    @Test
    void rejectsDuplicateMembershipRequest() {
        MembershipRepository membershipRepository = mock(MembershipRepository.class);
        UserRepository userRepository = mock(UserRepository.class);
        ClubRepository clubRepository = mock(ClubRepository.class);

        User student = new User();
        student.setId(3L);
        student.setEmail("student@club.edu");
        student.setRole(Role.STUDENT);

        Club club = new Club();
        club.setId(1L);
        club.setStatus(ClubStatus.ACTIVE);

        when(userRepository.findByEmail("student@club.edu")).thenReturn(Optional.of(student));
        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(membershipRepository.existsByStudent_IdAndClub_Id(3L, 1L)).thenReturn(true);

        MembershipService service = new MembershipService(membershipRepository, userRepository, clubRepository);

        assertThatThrownBy(() -> service.requestMembership("student@club.edu", 1L))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("already");
        verify(membershipRepository, never()).save(any());
    }
}
