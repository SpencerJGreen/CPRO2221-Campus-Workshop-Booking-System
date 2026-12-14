INSERT INTO workshop.workshop (title, category, presenter, duration_minutes, capacity, start_time)
VALUES ('Paper Plane Assembly', 'Crafts', 'Henry Flight', 120, 2, '2026-11-28 13:00:00');

INSERT INTO workshop.workshop (title, category, presenter, duration_minutes, capacity, start_time)
VALUES ('Horror Painting', 'Arts', 'Gwen Scares', 300, 2, '2027-02-06 14:00:00');

INSERT INTO workshop.app_user (full_name, email, password_hash, role)
VALUES ('Alyx Admin', 'alyxa@example.test', '$2a$10$vhX4YFYyXPD/Im1mpk22AePgmJREsZc9ZP7kPzKWZzbznYbKj4Jki', 'ADMIN');

INSERT INTO workshop.app_user (full_name, email, password_hash, role)
VALUES ('Sam Default', 'samd@example.test', '$2a$10$.ANE4ljaBWZ5km8gTpmQgunat78nBb.Zlt.KU2XFuwya1nTTwp8Pi', 'STUDENT');

INSERT INTO workshop.app_user (full_name, email, password_hash, role)
VALUES ('Sally User', 'sallyu@example.test', '$2a$10$.ANE4ljaBWZ5km8gTpmQgunat78nBb.Zlt.KU2XFuwya1nTTwp8Pi', 'STUDENT');

INSERT INTO workshop.booking (student_id, workshop_id, booked_at)
VALUES (2, 8, '2026-10-13 19:06:15');

INSERT INTO workshop.booking (student_id, workshop_id, booked_at)
VALUES (3, 8, '2026-12-14 08:06:52');

INSERT INTO workshop.booking (student_id, workshop_id, booked_at)
VALUES (2, 1, '2026-07-13 19:07:39');