package com.studentclub.repository;

import com.studentclub.entity.Role;
import com.studentclub.entity.User;
import com.studentclub.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRoleAndStatusOrderByFullNameAsc(Role role, UserStatus status);
    List<User> findAllByOrderByFullNameAsc();
}
