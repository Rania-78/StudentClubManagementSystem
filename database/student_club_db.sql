CREATE DATABASE IF NOT EXISTS student_club_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_club_db;


CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS clubs (
    club_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    club_name VARCHAR(120) NOT NULL UNIQUE,
    description VARCHAR(600) NOT NULL,
    category VARCHAR(80) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    leader_id BIGINT NULL,
    CONSTRAINT fk_club_leader FOREIGN KEY (leader_id) REFERENCES users(user_id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS memberships (
    membership_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    club_id BIGINT NOT NULL,
    request_date DATE NOT NULL,
    join_date DATE NULL,
    membership_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    CONSTRAINT uq_student_club UNIQUE (student_id, club_id),
    CONSTRAINT fk_membership_student FOREIGN KEY (student_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_membership_club FOREIGN KEY (club_id) REFERENCES clubs(club_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS events (
    event_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    club_id BIGINT NOT NULL,
    title VARCHAR(140) NOT NULL,
    description VARCHAR(800) NOT NULL,
    event_date DATE NOT NULL,
    event_time TIME NOT NULL,
    location VARCHAR(160) NOT NULL,
    event_status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
    CONSTRAINT fk_event_club FOREIGN KEY (club_id) REFERENCES clubs(club_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS event_registrations (
    registration_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    event_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    registration_date DATE NOT NULL,
    registration_status VARCHAR(20) NOT NULL DEFAULT 'REGISTERED',
    CONSTRAINT uq_event_student UNIQUE (event_id, student_id),
    CONSTRAINT fk_registration_event FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
    CONSTRAINT fk_registration_student FOREIGN KEY (student_id) REFERENCES users(user_id) ON DELETE CASCADE
);


INSERT IGNORE INTO users (user_id, full_name, email, password, role, status, created_at) VALUES
(1, 'System Administrator', 'admin@club.edu', '$2y$10$OONWkdJv3o/JtN6aA2NZY.KdUggtQjYBzIuMjXx0oxlADZBpLNJPW', 'ADMIN', 'ACTIVE', NOW()),
(2, 'Noura Alharbi', 'leader@club.edu', '$2y$10$5ktmy.Csvq2BwyeaAcld8.09wICHNla8P/k26ti8R6Pxqa0F5F93u', 'CLUB_LEADER', 'ACTIVE', NOW()),
(3, 'Sara Ahmed', 'student@club.edu', '$2y$10$cVfARk4FTwSKlYi1AHEv2uXLtn3tToXK0PRSpRuIlAsh.YZpLe3cW', 'STUDENT', 'ACTIVE', NOW()),
(4, 'Lama Saleh', 'student2@club.edu', '$2y$10$cVfARk4FTwSKlYi1AHEv2uXLtn3tToXK0PRSpRuIlAsh.YZpLe3cW', 'STUDENT', 'ACTIVE', NOW());

INSERT IGNORE INTO clubs (club_id, club_name, description, category, status, leader_id) VALUES
(1, 'Programming Club', 'A club for students who enjoy programming practice, simple workshops, and technical activities.', 'Technology', 'ACTIVE', 2),
(2, 'Reading Club', 'A student club that organizes reading sessions and book discussions during the semester.', 'Culture', 'ACTIVE', NULL),
(3, 'Volunteering Club', 'A club that supports student participation in university volunteering activities.', 'Community', 'ACTIVE', NULL);

INSERT IGNORE INTO memberships (membership_id, student_id, club_id, request_date, join_date, membership_status) VALUES
(1, 4, 1, CURRENT_DATE, NULL, 'PENDING');

INSERT IGNORE INTO events (event_id, club_id, title, description, event_date, event_time, location, event_status) VALUES
(1, 1, 'Java Basics Workshop', 'A short student workshop that reviews basic Java classes and objects.', DATE_ADD(CURRENT_DATE, INTERVAL 7 DAY), '11:00:00', 'Computer Lab 2', 'OPEN'),
(2, 2, 'Book Discussion', 'A simple discussion session about the selected book of the month.', DATE_ADD(CURRENT_DATE, INTERVAL 10 DAY), '12:30:00', 'Student Center', 'OPEN');
