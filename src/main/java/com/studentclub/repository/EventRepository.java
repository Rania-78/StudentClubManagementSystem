package com.studentclub.repository;

import com.studentclub.entity.Event;
import com.studentclub.entity.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByEventStatusOrderByEventDateAscEventTimeAsc(EventStatus status);
    List<Event> findByClub_Leader_IdOrderByEventDateDesc(Long leaderId);
    List<Event> findByClub_IdOrderByEventDateAscEventTimeAsc(Long clubId);
}
