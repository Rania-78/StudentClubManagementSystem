package com.studentclub.service;

import com.studentclub.entity.*;
import com.studentclub.repository.*;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class EventServiceTest {
    @Test
    void rejectsDuplicateEventRegistration() {
        EventRepository eventRepository = mock(EventRepository.class);
        EventRegistrationRepository registrationRepository = mock(EventRegistrationRepository.class);
        UserRepository userRepository = mock(UserRepository.class);
        ClubRepository clubRepository = mock(ClubRepository.class);

        User student = new User();
        student.setId(3L);
        student.setEmail("student@club.edu");
        student.setRole(Role.STUDENT);

        Event event = new Event();
        event.setId(1L);
        event.setEventStatus(EventStatus.OPEN);

        when(userRepository.findByEmail("student@club.edu")).thenReturn(Optional.of(student));
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        when(registrationRepository.existsByEvent_IdAndStudent_Id(1L, 3L)).thenReturn(true);

        EventService service = new EventService(eventRepository, registrationRepository, userRepository, clubRepository);

        assertThatThrownBy(() -> service.register("student@club.edu", 1L))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("already registered");
        verify(registrationRepository, never()).save(any());
    }
}
