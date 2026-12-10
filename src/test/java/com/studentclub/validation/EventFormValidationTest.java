package com.studentclub.validation;

import com.studentclub.dto.EventForm;
import com.studentclub.entity.EventStatus;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

class EventFormValidationTest {
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void rejectsPastEventDate() {
        EventForm form = new EventForm();
        form.setTitle("Old Event");
        form.setDescription("This form is used to test input validation.");
        form.setEventDate(LocalDate.now().minusDays(1));
        form.setEventTime(LocalTime.of(10, 0));
        form.setLocation("Room 1");
        form.setEventStatus(EventStatus.OPEN);

        assertThat(validator.validate(form))
            .anyMatch(violation -> violation.getPropertyPath().toString().equals("eventDate"));
    }
}
