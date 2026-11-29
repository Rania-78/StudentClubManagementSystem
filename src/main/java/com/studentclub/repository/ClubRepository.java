package com.studentclub.repository;

import com.studentclub.entity.Club;
import com.studentclub.entity.ClubStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClubRepository extends JpaRepository<Club, Long> {
    List<Club> findByStatusOrderByClubNameAsc(ClubStatus status);
    List<Club> findAllByOrderByClubNameAsc();
    Optional<Club> findFirstByLeaderId(Long leaderId);
}
