package com.studentclub.service;

import com.studentclub.entity.Role;
import com.studentclub.entity.User;
import com.studentclub.entity.UserStatus;
import com.studentclub.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CustomUserDetailsServiceTest {
    @Test
    void loadsActiveUserWithCorrectRole() {
        UserRepository repository = mock(UserRepository.class);
        User user = new User();
        user.setEmail("student@test.com");
        user.setPassword("encoded-password");
        user.setRole(Role.STUDENT);
        user.setStatus(UserStatus.ACTIVE);
        when(repository.findByEmail("student@test.com")).thenReturn(Optional.of(user));

        CustomUserDetailsService service = new CustomUserDetailsService(repository);
        UserDetails details = service.loadUserByUsername("student@test.com");

        assertThat(details.isEnabled()).isTrue();
        assertThat(details.getAuthorities()).extracting("authority").contains("ROLE_STUDENT");
    }
}
