package com.studentclub.service;

import com.studentclub.dto.EventForm;
import com.studentclub.entity.*;
import com.studentclub.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final EventRegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final ClubRepository clubRepository;

    public EventService(EventRepository eventRepository, EventRegistrationRepository registrationRepository,
                        UserRepository userRepository, ClubRepository clubRepository) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
    }

    public List<Event> getOpenEvents() {
        return eventRepository.findByEventStatusOrderByEventDateAscEventTimeAsc(EventStatus.OPEN);
    }

    public Event getEvent(Long id) {
        return eventRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Event not found"));
    }

    public List<EventRegistration> getStudentRegistrations(String email) {
        User student = getUser(email);
        return registrationRepository.findByStudent_IdOrderByRegistrationDateDesc(student.getId());
    }

    @Transactional
    public EventRegistration register(String email, Long eventId) {
        User student = getUser(email);
        if (student.getRole() != Role.STUDENT) {
            throw new IllegalStateException("Only students can register for events");
        }
        Event event = getEvent(eventId);
        if (event.getEventStatus() != EventStatus.OPEN) {
            throw new IllegalStateException("Registration is closed for this event");
        }
        if (registrationRepository.existsByEvent_IdAndStudent_Id(eventId, student.getId())) {
            throw new IllegalStateException("You are already registered for this event");
        }

        EventRegistration registration = new EventRegistration();
        registration.setEvent(event);
        registration.setStudent(student);
        registration.setRegistrationDate(LocalDate.now());
        registration.setRegistrationStatus(RegistrationStatus.REGISTERED);
        return registrationRepository.save(registration);
    }

    public List<Event> getLeaderEvents(String email) {
        User leader = getUser(email);
        return eventRepository.findByClub_Leader_IdOrderByEventDateDesc(leader.getId());
    }

    public EventForm getFormForLeader(Long eventId, String email) {
        Event event = getLeaderEvent(eventId, email);
        EventForm form = new EventForm();
        form.setTitle(event.getTitle());
        form.setDescription(event.getDescription());
        form.setEventDate(event.getEventDate());
        form.setEventTime(event.getEventTime());
        form.setLocation(event.getLocation());
        form.setEventStatus(event.getEventStatus());
        return form;
    }

    @Transactional
    public Event createEvent(String email, EventForm form) {
        User leader = getUser(email);
        Club club = clubRepository.findFirstByLeaderId(leader.getId())
            .orElseThrow(() -> new IllegalStateException("No club is assigned to this leader"));
        Event event = new Event();
        applyForm(event, form);
        event.setClub(club);
        return eventRepository.save(event);
    }

    @Transactional
    public Event updateEvent(Long eventId, String email, EventForm form) {
        Event event = getLeaderEvent(eventId, email);
        applyForm(event, form);
        return eventRepository.save(event);
    }

    @Transactional
    public void deleteEvent(Long eventId, String email) {
        Event event = getLeaderEvent(eventId, email);
        eventRepository.delete(event);
    }

    public List<EventRegistration> getEventRegistrations(Long eventId, String email) {
        getLeaderEvent(eventId, email);
        return registrationRepository.findByEvent_IdOrderByRegistrationDateAsc(eventId);
    }

    private Event getLeaderEvent(Long eventId, String email) {
        User leader = getUser(email);
        Event event = getEvent(eventId);
        if (event.getClub().getLeader() == null || !event.getClub().getLeader().getId().equals(leader.getId())) {
            throw new IllegalStateException("You cannot manage another club's event");
        }
        return event;
    }

    private User getUser(String email) {
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    private void applyForm(Event event, EventForm form) {
        event.setTitle(form.getTitle().trim());
        event.setDescription(form.getDescription().trim());
        event.setEventDate(form.getEventDate());
        event.setEventTime(form.getEventTime());
        event.setLocation(form.getLocation().trim());
        event.setEventStatus(form.getEventStatus());
    }
}
