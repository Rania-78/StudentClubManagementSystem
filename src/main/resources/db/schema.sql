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
