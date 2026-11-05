
DROP TABLE IF EXISTS Animal_action CASCADE;
DROP TABLE IF EXISTS Membership CASCADE;
DROP TABLE IF EXISTS Territory_of_pack CASCADE;
DROP TABLE IF EXISTS Animal CASCADE;
DROP TABLE IF EXISTS Location CASCADE;
DROP TABLE IF EXISTS Pack CASCADE;
DROP TABLE IF EXISTS Action_type CASCADE;
DROP TABLE IF EXISTS Role CASCADE;
DROP TABLE IF EXISTS Location_type CASCADE;
DROP TABLE IF EXISTS Species CASCADE;

CREATE TABLE Species(
    species_ID SERIAL PRIMARY KEY,
    name_of_species VARCHAR(25) NOT NULL
);

CREATE TABLE Location_type(
    location_type_ID SERIAL PRIMARY KEY,
    type_of_location VARCHAR(50) NOT NULL,
    purpose VARCHAR(30) NOT NULL
);

CREATE TABLE Role(
    role_ID SERIAL PRIMARY KEY,
    name_of_role VARCHAR(20) NOT NULL,
    hierarchy SMALLINT NOT NULL
);

CREATE TABLE Pack(
    pack_ID SERIAL PRIMARY KEY,
    size INTEGER NOT NULL
);

CREATE TABLE Action_type(
    action_type_ID SERIAL PRIMARY KEY,
    name_of_action VARCHAR(50) NOT NULL
);

CREATE TABLE Location(
    location_ID SERIAL PRIMARY KEY,
    coordinates POINT NOT NULL,
    location_type_ID INTEGER NOT NULL,
    FOREIGN KEY (location_type_ID) REFERENCES Location_type(location_type_ID) ON DELETE CASCADE
);

CREATE TABLE Territory_of_pack(
    TofP_ID SERIAL PRIMARY KEY,
    pack_ID INTEGER NOT NULL,
    FOREIGN KEY (pack_ID) REFERENCES Pack(pack_ID) ON DELETE CASCADE,
    location_ID INTEGER NOT NULL,
    FOREIGN KEY (location_ID) REFERENCES Location(location_ID) ON DELETE CASCADE,
    occupied_date DATE NOT NULL
);

CREATE TABLE Animal(
    animal_ID SERIAL PRIMARY KEY,
    species_ID INTEGER NOT NULL,
    FOREIGN KEY (species_ID) REFERENCES Species(species_ID) ON DELETE CASCADE,
    name VARCHAR(25) NOT NULL,
    sex VARCHAR(3) NOT NULL, 
    location_ID INTEGER NOT NULL,
    FOREIGN KEY (location_ID) REFERENCES Location(location_ID) ON DELETE CASCADE
);

CREATE TABLE Membership(
    membership_ID SERIAL PRIMARY KEY,
    animal_ID INTEGER NOT NULL,
    FOREIGN KEY (animal_ID) REFERENCES Animal(animal_ID) ON DELETE CASCADE,
    role_ID INTEGER NOT NULL,
    FOREIGN KEY (role_ID) REFERENCES Role(role_ID) ON DELETE CASCADE,
    pack_ID INTEGER NOT NULL,
    FOREIGN KEY (pack_ID) REFERENCES Pack(pack_ID) ON DELETE CASCADE,
    joining_date DATE NOT NULL
);

CREATE TABLE Animal_action(
    animal_action_ID SERIAL PRIMARY KEY,
    animal_ID INTEGER NOT NULL,
    FOREIGN KEY (animal_ID) REFERENCES Animal(animal_ID) ON DELETE CASCADE,
    action_type_ID INTEGER NOT NULL,
    FOREIGN KEY (action_type_ID) REFERENCES Action_type(action_type_ID) ON DELETE CASCADE,
    execution_time TIMESTAMP NOT NULL
);

INSERT INTO Species(name_of_species)
VALUES ('гиена'),
('волк');

INSERT INTO Location_type(type_of_location, purpose)
VALUES ('ручей', 'водопой'),
('пещера', 'убежище'),
('озеро','водопой'),
('озеро','купание'),
('склон','перемещение');

INSERT INTO Location(coordinates, location_type_ID)
VALUES ('(40.990, 78.707)', 1), 
('(40.940, 77.15)', 4), 
('(41.25, 76.38)', 2),
('(41.217, 76.163)', 1),
('(39.893789, 72.430563)', 4),
('(36.594642, 71.081595)', 4);


INSERT INTO Role(name_of_role, hierarchy)
VALUES ('вожак', 1),
('член стаи', 2);

INSERT INTO Pack(size)
VALUES (3),
(4),
(1);

INSERT INTO Action_type(name_of_action)
VALUES ('спать'),
('гулять'),
('пить воду'),
('охотиться');

INSERT INTO Territory_of_pack(pack_ID, location_ID, occupied_date)
VALUES (1, 6, '2026-01-14'),
(2, 1, '2026-01-15'),
(2, 2, '2026-01-14'),
(2, 3, '2026-03-01'),
(3, 5, '2026-02-01');

INSERT INTO Animal(species_ID, name, sex, location_ID)
VALUES (1, 'Александр', 'муж', 1),
(1, 'Кирилл', 'муж', 2),
(1, 'Полина', 'жен', 3),
(1, 'Николай', 'муж', 2), 
(2, 'Алексей', 'муж', 6), 
(2, 'Данил', 'муж', 6), 
(2, 'Мария', 'жен', 6), 
(1, 'Святослав', 'муж', 5); 

INSERT INTO Membership(animal_ID, role_ID, pack_ID, joining_date)
VALUES (1, 1, 2, '2026-03-03'),
(2, 2, 2, '2026-03-02'),
(3, 2, 2, '2026-01-23'),
(4, 2, 2, '2026-02-28'),
(5, 1, 1, '2026-02-14'),
(6, 2, 1, '2025-12-31'),
(7, 2, 1, '2026-01-30'),
(8, 1, 3, '2026-02-07');

INSERT INTO Animal_action(animal_ID, action_type_ID, execution_time)
VALUES (3, 1, '2026-03-04 04:30:06'),
(1, 3, '2026-03-04 07:15:36'),
(3, 3, '2026-03-04 07:15:36'),
(7, 2, '2026-02-28 18:43:12');

SELECT * FROM Pack;
SELECT * FROM Role;
SELECT * FROM Action_type;
SELECT * FROM Animal_action;
SELECT * FROM Membership;
SELECT * FROM Animal;
SELECT * FROM Location_type;
SELECT * FROM Territory_of_pack;
SELECT * FROM Species;
SELECT * FROM Location;

-- function update pack size
CREATE OR REPLACE FUNCTION update_pack_size()
RETURNS TRIGGER AS $$
BEGIN
    IF (TG_OP = 'INSERT') THEN
    UPDATE Pack SET size = size + 1 WHERE pack_id = NEW.pack_id;
    ELSIF (TG_OP = 'DELETE') THEN 
    UPDATE Pack SET size = size - 1 WHERE pack_id = OLD.pack_id;
    ELSIF (TG_OP = 'UPDATE') THEN 
        IF (OLD.pack_id is DISTINCT from NEW.pack_id) THEN  
            UPDATE Pack SET size = size - 1 WHERE pack_id = OLD.pack_id;
            UPDATE Pack SET size = size + 1 WHERE pack_id = NEW.pack_id;
        END IF;
    END IF;
    RETURN NULL;
END;
$$ LANGUAGE plpgsql;
-- trigger
CREATE TRIGGER trg_membership_size
AFTER INSERT OR DELETE OR UPDATE ON Membership
FOR EACH ROW EXECUTE FUNCTION update_pack_size();

-- function check leader
CREATE OR REPLACE FUNCTION check_leader()
RETURNS TRIGGER AS $$
DECLARE 
leader_role_id INTEGER;
curr_leaders INTEGER;
BEGIN
SELECT role_id INTO leader_role_id FROM Role WHERE hierarchy = 1 LIMIT 1;
IF (NEW.role_id = leader_role_id) THEN
SELECT COUNT(*) INTO curr_leaders
FROM Membership
WHERE pack_id = NEW.pack_id AND role_id = leader_role_id;
IF (curr_leaders > 0) THEN
RAISE EXCEPTION 'В этой стае уже есть лидер!';
END IF;
END IF;
RETURN NEW;
END;
$$ LANGUAGE plpgsql;
-- triger
CREATE TRIGGER trg_check_leader
BEFORE INSERT OR UPDATE ON Membership
FOR EACH ROW EXECUTE FUNCTION check_leader();