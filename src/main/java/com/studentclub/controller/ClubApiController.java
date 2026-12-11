package com.studentclub.controller;

import com.studentclub.dto.ClubApiDto;
import com.studentclub.dto.EventApiDto;
import com.studentclub.entity.Club;
import com.studentclub.entity.Event;
import com.studentclub.repository.EventRepository;
import com.studentclub.service.ClubService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubApiController {
    private final ClubService clubService;
    private final EventRepository eventRepository;

    public ClubApiController(ClubService clubService, EventRepository eventRepository) {
        this.clubService = clubService;
        this.eventRepository = eventRepository;
    }

    @GetMapping
    public List<ClubApiDto> clubs() {
        return clubService.getActiveClubs().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ClubApiDto club(@PathVariable Long id) {
        return toDto(clubService.getClub(id));
    }

    @GetMapping("/{id}/events")
    public List<EventApiDto> events(@PathVariable Long id) {
        clubService.getClub(id);
        return eventRepository.findByClub_IdOrderByEventDateAscEventTimeAsc(id).stream()
            .map(this::toDto)
            .toList();
    }

    private ClubApiDto toDto(Club club) {
        return new ClubApiDto(
            club.getId(),
            club.getClubName(),
            club.getCategory(),
            club.getStatus().name(),
            club.getLeader() == null ? null : club.getLeader().getFullName()
        );
    }

    private EventApiDto toDto(Event event) {
        return new EventApiDto(
            event.getId(), event.getTitle(), event.getEventDate(), event.getEventTime(),
            event.getLocation(), event.getEventStatus().name()
        );
    }
}
