package com.studentclub.dto;

import com.studentclub.entity.ClubStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ClubForm {
    @NotBlank
    @Size(max = 120)
    private String clubName;

    @NotBlank
    @Size(max = 600)
    private String description;

    @NotBlank
    @Size(max = 80)
    private String category;

    @NotNull
    private ClubStatus status = ClubStatus.ACTIVE;

    private Long leaderId;

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public ClubStatus getStatus() { return status; }
    public void setStatus(ClubStatus status) { this.status = status; }
    public Long getLeaderId() { return leaderId; }
    public void setLeaderId(Long leaderId) { this.leaderId = leaderId; }
}
