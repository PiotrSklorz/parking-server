CREATE TABLE IF NOT EXISTS parkings (
    id SERIAl PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS spots (
    id SERIAl PRIMARY KEY,
    sector VARCHAR(15) NOT NULL,
    number INTEGER NOT NULL,
    is_occupied BOOLEAN NOT NULL,
    parking_id INTEGER NOT NULL,
    CONSTRAINT fk_parking FOREIGN KEY (parking_id) REFERENCES parkings(id) ON DELETE CASCADE,
    CONSTRAINT uq_parking_sector_number UNIQUE (parking_id, sector, number)
);

CREATE TABLE IF NOT EXISTS license_plates (
    id SERIAl PRIMARY KEY,
    number VARCHAR(63) NOT NULL,
    parking_id INTEGER
);

INSERT INTO parkings (name) VALUES
('Arena Gliwice'),
('Tarmilo');

INSERT INTO spots (sector, number, is_occupied, parking_id) VALUES
('A', 1, true, 1),
('A', 2, true, 1),
('A', 3, false, 1),
('A', 4, false, 1),
('B', 1, false, 1),
('B', 2, false, 1),
('C', 1, true, 1);

INSERT INTO license_plates (number, parking_id) VALUES
('STA50322', 1),
('STA211F', 2),
('ITA12311', 2),
('BOB0001', 3),
('BOB2A3S', 1),
('STA12345', 1);