package com.studentclub.service;

import com.studentclub.entity.Club;
import com.studentclub.entity.ClubStatus;
import com.studentclub.repository.ClubRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubService {
    private final ClubRepository clubRepository;

    public ClubService(ClubRepository clubRepository) {
        this.clubRepository = clubRepository;
    }

    public List<Club> getActiveClubs() {
        return clubRepository.findByStatusOrderByClubNameAsc(ClubStatus.ACTIVE);
    }

    public Club getClub(Long id) {
        return clubRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Club not found"));
    }
}
