package com.studentclub.service;

import com.studentclub.entity.*;
import com.studentclub.repository.ClubRepository;
import com.studentclub.repository.MembershipRepository;
import com.studentclub.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final ClubRepository clubRepository;

    public MembershipService(MembershipRepository membershipRepository, UserRepository userRepository,
                             ClubRepository clubRepository) {
        this.membershipRepository = membershipRepository;
        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
    }

    @Transactional
    public Membership requestMembership(String email, Long clubId) {
        User student = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (student.getRole() != Role.STUDENT) {
            throw new IllegalStateException("Only students can request club membership");
        }
        Club club = clubRepository.findById(clubId)
            .orElseThrow(() -> new IllegalArgumentException("Club not found"));
        if (club.getStatus() != ClubStatus.ACTIVE) {
            throw new IllegalStateException("This club is not active");
        }
        if (membershipRepository.existsByStudent_IdAndClub_Id(student.getId(), club.getId())) {
            throw new IllegalStateException("You already have a membership request for this club");
        }

        Membership membership = new Membership();
        membership.setStudent(student);
        membership.setClub(club);
        membership.setRequestDate(LocalDate.now());
        membership.setMembershipStatus(MembershipStatus.PENDING);
        return membershipRepository.save(membership);
    }

    public List<Membership> getStudentMemberships(String email) {
        User student = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return membershipRepository.findByStudent_IdOrderByRequestDateDesc(student.getId());
    }

    public List<Membership> getLeaderRequests(String email) {
        User leader = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return membershipRepository.findByClub_Leader_IdOrderByRequestDateDesc(leader.getId());
    }

    public List<Membership> getLeaderMembers(String email) {
        User leader = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Club club = clubRepository.findFirstByLeaderId(leader.getId())
            .orElseThrow(() -> new IllegalStateException("No club is assigned to this leader"));
        return membershipRepository.findByClub_IdAndMembershipStatusOrderByJoinDateAsc(club.getId(), MembershipStatus.APPROVED);
    }

    @Transactional
    public void approve(Long membershipId, String leaderEmail) {
        Membership membership = getLeaderMembership(membershipId, leaderEmail);
        membership.setMembershipStatus(MembershipStatus.APPROVED);
        membership.setJoinDate(LocalDate.now());
        membershipRepository.save(membership);
    }

    @Transactional
    public void reject(Long membershipId, String leaderEmail) {
        Membership membership = getLeaderMembership(membershipId, leaderEmail);
        membership.setMembershipStatus(MembershipStatus.REJECTED);
        membership.setJoinDate(null);
        membershipRepository.save(membership);
    }

    private Membership getLeaderMembership(Long membershipId, String leaderEmail) {
        User leader = userRepository.findByEmail(leaderEmail)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Membership membership = membershipRepository.findById(membershipId)
            .orElseThrow(() -> new IllegalArgumentException("Membership request not found"));
        if (membership.getClub().getLeader() == null || !membership.getClub().getLeader().getId().equals(leader.getId())) {
            throw new IllegalStateException("You cannot manage requests for another club");
        }
        return membership;
    }
}
