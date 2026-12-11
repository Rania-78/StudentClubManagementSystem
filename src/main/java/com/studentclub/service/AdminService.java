package com.studentclub.service;

import com.studentclub.dto.ClubForm;
import com.studentclub.entity.*;
import com.studentclub.repository.ClubRepository;
import com.studentclub.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminService {
    private final ClubRepository clubRepository;
    private final UserRepository userRepository;

    public AdminService(ClubRepository clubRepository, UserRepository userRepository) {
        this.clubRepository = clubRepository;
        this.userRepository = userRepository;
    }

    public List<Club> getClubs() {
        return clubRepository.findAllByOrderByClubNameAsc();
    }

    public List<User> getUsers() {
        return userRepository.findAllByOrderByFullNameAsc();
    }

    public List<User> getAvailableLeaders() {
        return userRepository.findByRoleAndStatusOrderByFullNameAsc(Role.CLUB_LEADER, UserStatus.ACTIVE);
    }

    public ClubForm getClubForm(Long id) {
        Club club = getClub(id);
        ClubForm form = new ClubForm();
        form.setClubName(club.getClubName());
        form.setDescription(club.getDescription());
        form.setCategory(club.getCategory());
        form.setStatus(club.getStatus());
        form.setLeaderId(club.getLeader() == null ? null : club.getLeader().getId());
        return form;
    }

    @Transactional
    public Club createClub(ClubForm form) {
        Club club = new Club();
        applyForm(club, form);
        return clubRepository.save(club);
    }

    @Transactional
    public Club updateClub(Long id, ClubForm form) {
        Club club = getClub(id);
        applyForm(club, form);
        return clubRepository.save(club);
    }

    @Transactional
    public void deleteClub(Long id) {
        clubRepository.delete(getClub(id));
    }

    @Transactional
    public void toggleUserStatus(Long id, String currentAdminEmail) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (user.getEmail().equalsIgnoreCase(currentAdminEmail)) {
            throw new IllegalStateException("The administrator cannot deactivate the current account");
        }
        user.setStatus(user.getStatus() == UserStatus.ACTIVE ? UserStatus.INACTIVE : UserStatus.ACTIVE);
        userRepository.save(user);
    }

    private Club getClub(Long id) {
        return clubRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Club not found"));
    }

    private void applyForm(Club club, ClubForm form) {
        club.setClubName(form.getClubName().trim());
        club.setDescription(form.getDescription().trim());
        club.setCategory(form.getCategory().trim());
        club.setStatus(form.getStatus());
        if (form.getLeaderId() == null) {
            club.setLeader(null);
        } else {
            User leader = userRepository.findById(form.getLeaderId())
                .orElseThrow(() -> new IllegalArgumentException("Club leader not found"));
            if (leader.getRole() != Role.CLUB_LEADER || leader.getStatus() != UserStatus.ACTIVE) {
                throw new IllegalStateException("The selected user is not an active club leader");
            }
            club.setLeader(leader);
        }
    }
}
