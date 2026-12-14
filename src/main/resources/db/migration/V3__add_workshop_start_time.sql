# Altering table to start_time
alter table workshop
    add start_time datetime;

# Updating records to include start_time
UPDATE workshop.workshop t
SET t.start_time = '2026-12-05 08:00:00'
WHERE t.id = 1;

UPDATE workshop.workshop t
SET t.start_time = '2026-12-12 08:00:00'
WHERE t.id = 2;

UPDATE workshop.workshop t
SET t.start_time = '2027-01-02 13:00:00'
WHERE t.id = 3;

UPDATE workshop.workshop t
SET t.start_time = '2027-01-09 10:00:00'
WHERE t.id = 4;

UPDATE workshop.workshop t
SET t.start_time = '2027-01-16 14:00:00'
WHERE t.id = 5;

UPDATE workshop.workshop t
SET t.start_time = '2026-01-30 13:00:00'
WHERE t.id = 6;

# Altering table to make start_time not null
alter table workshop
    modify  start_time datetime not null;