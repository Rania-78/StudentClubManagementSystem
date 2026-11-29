package com.studentclub.repository;

import com.studentclub.entity.Membership;
import com.studentclub.entity.MembershipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
    boolean existsByStudent_IdAndClub_Id(Long studentId, Long clubId);
    List<Membership> findByStudent_IdOrderByRequestDateDesc(Long studentId);
    List<Membership> findByClub_Leader_IdOrderByRequestDateDesc(Long leaderId);
    List<Membership> findByClub_IdAndMembershipStatusOrderByJoinDateAsc(Long clubId, MembershipStatus status);
    long countByMembershipStatus(MembershipStatus status);
}
