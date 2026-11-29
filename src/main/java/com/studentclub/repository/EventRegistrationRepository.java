package com.studentclub.repository;

import com.studentclub.entity.EventRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {
    boolean existsByEvent_IdAndStudent_Id(Long eventId, Long studentId);
    List<EventRegistration> findByStudent_IdOrderByRegistrationDateDesc(Long studentId);
    List<EventRegistration> findByEvent_IdOrderByRegistrationDateAsc(Long eventId);
}
