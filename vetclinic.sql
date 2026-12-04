DROP DATABASE IF EXISTS vetclinic;

CREATE DATABASE vetclinic;

USE vetclinic;

-- Ägarens namn och telefonnummer upprepas på flera rader.
-- Om ägarens telefonnummer ändras måste det uppdateras på flera ställen.
-- Om man missar en rad kan databasen innehålla olika telefonnummer för samma ägare.


CREATE TABLE owner (
                       owner_id INT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(100),
                       phone VARCHAR(20)
);


CREATE TABLE pet (
                     pet_id INT AUTO_INCREMENT PRIMARY KEY,
                     name VARCHAR(100),
                     species VARCHAR(50),
                     owner_id INT,
                     FOREIGN KEY (owner_id) REFERENCES owner(owner_id)
);


CREATE TABLE visit (
                       visit_id INT AUTO_INCREMENT PRIMARY KEY,
                       pet_id INT,
                       visit_date DATE,
                       diagnosis VARCHAR(255),
                       fee DECIMAL(10,2),
                       FOREIGN KEY (pet_id) REFERENCES pet(pet_id)
);


INSERT INTO owner (name, phone) VALUES
                                    ('Anna Berg', '070-111 11 11'),
                                    ('Erik Holm', '070-222 22 22'),
                                    ('Sara Lind', '070-333 33 33');


INSERT INTO pet (name, species, owner_id) VALUES
                                              ('Rex', 'Hund', 1),
                                              ('Misse', 'Katt', 1),
                                              ('Bella', 'Hund', 2),
                                              ('Pelle', 'Kanin', 3);


INSERT INTO visit (pet_id, visit_date, diagnosis, fee) VALUES
                                                (1, '2026-01-10', 'Vaccination', 450),
                                                (1, '2026-03-02', 'Klokklippning', 150),
                                                (2, '2026-02-14', 'Öroninflammation', 600),
                                                (3, '2026-01-20', 'Hälta', 800),
                                                (3, '2026-04-05', 'Kontroll', 300),
                                                (4, '2026-02-28', 'Tandkontroll', 350);


INSERT INTO owner (name, phone)
VALUES ('Jonathan Rånge', '070-000 00 00');

SET @new_owner_id = LAST_INSERT_ID();

INSERT INTO pet (name, species, owner_id)
VALUES ('Skalman', 'Sköldpadda', @new_owner_id);


SELECT COUNT(*) AS antal_agare FROM owner;
-- Antal ägare: 4

SELECT COUNT(*) AS antal_djur FROM pet;
-- Antal djur: 5

SELECT COUNT(*) AS antal_besok FROM visit;
-- Antal besök: 6


SELECT
    owner.name AS agare,
    pet.name AS djur,
    pet.species AS art,
    visit.visit_date AS besoksdatum,
    visit.diagnosis AS diagnos,
    visit.fee AS kostnad
FROM owner
         JOIN pet ON owner.owner_id = pet.owner_id
         JOIN visit ON pet.pet_id = visit.pet_id
ORDER BY owner.name, pet.name, visit.visit_date;


ALTER TABLE pet
    MODIFY name VARCHAR(100) NOT NULL;

ALTER TABLE owner
    ADD CONSTRAINT unique_phone UNIQUE (phone);

ALTER TABLE visit
    ADD CONSTRAINT check_fee CHECK (fee >= 0);

INSERT INTO owner (name, phone)
VALUES ('Test Person', '070-111 11 11');

-- FELMEDDELANDE:
-- [2026-12-03 17:07:47:629] [23000][1062] Duplicate entry '070-111 11 11' for key 'owner.unique_phone'

INSERT INTO visit (pet_id, visit_date, diagnosis, fee)
VALUES (1, '2026-05-01', 'Testbesök', -100);

-- FELMEDDELANDE:
-- [2026-12-03 17:08:36:596] [HY000][3819] Check constraint 'check_fee' is violated.


START TRANSACTION;

INSERT INTO owner (name, phone)
VALUES ('Lisa Svensson', '070-444 44 44');

SET @lisa_id = LAST_INSERT_ID();

UPDATE pet
SET owner_id = @lisa_id
WHERE name = 'Rex';

COMMIT;