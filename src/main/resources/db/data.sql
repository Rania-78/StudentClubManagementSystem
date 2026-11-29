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
