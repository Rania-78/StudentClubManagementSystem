package com.studentclub.repository;

import com.studentclub.entity.Club;
import com.studentclub.entity.ClubStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class DatabaseRepositoryIntegrationTest {
    @Autowired
    private ClubRepository clubRepository;

    @Test
    void savesAndReadsClub() {
        Club club = new Club();
        club.setClubName("Testing Club");
        club.setDescription("Created by the database integration test.");
        club.setCategory("Academic");
        club.setStatus(ClubStatus.ACTIVE);

        Club saved = clubRepository.save(club);

        assertThat(saved.getId()).isNotNull();
        assertThat(clubRepository.findById(saved.getId())).isPresent();
    }
}
