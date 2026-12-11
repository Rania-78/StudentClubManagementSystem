package com.studentclub.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record EventApiDto(Long id, String title, LocalDate date, LocalTime time, String location, String status) {
}
