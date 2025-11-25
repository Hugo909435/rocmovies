-- Insertion des styles
INSERT INTO style (stylename) VALUES ('Science-Fiction');
INSERT INTO style (stylename) VALUES ('Action');
INSERT INTO style (stylename) VALUES ('Thriller');
INSERT INTO style (stylename) VALUES ('Drame');

-- Insertion des producteurs
INSERT INTO productor (name) VALUES ('Warner Bros');
INSERT INTO productor (name) VALUES ('Universal Pictures');
INSERT INTO productor (name) VALUES ('Paramount Pictures');
INSERT INTO productor (name) VALUES ('20th Century Fox');

-- Insertion des acteurs
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('DiCaprio', 'Leonardo', '1974-11-11');
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('Hanks', 'Tom', '1956-07-09');
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('Johansson', 'Scarlett', '1984-11-22');
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('Freeman', 'Morgan', '1937-06-01');
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('McConaughey', 'Matthew', '1969-11-04');
INSERT INTO actor (lastname, firstname, birthdate) VALUES ('Hathaway', 'Anne', '1982-11-12');

-- Insertion des films
-- styleid: 1=SF, 2=Action, 3=Thriller, 4=Drame
-- producedby: 1=Warner Bros, 2=Universal, 3=Paramount, 4=Fox
INSERT INTO movie (title, styleid, productionyear, reference, producedby)
VALUES ('Interstellar', 1, 2014, 'USA-000001', 3);

INSERT INTO movie (title, styleid, productionyear, reference, producedby)
VALUES ('Inception', 1, 2010, 'USA-000002', 1);

INSERT INTO movie (title, styleid, productionyear, reference, producedby)
VALUES ('Shutter Island', 3, 2010, 'USA-000003', 3);

INSERT INTO movie (title, styleid, productionyear, reference, producedby)
VALUES ('Cloud Atlas', 1, 2012, 'USA-000004', 1);

INSERT INTO movie (title, styleid, productionyear, reference, producedby)
VALUES ('Seven Pounds', 4, 2008, 'USA-000005', 4);

-- Insertion des rôles
-- actorid: 1=DiCaprio, 2=Hanks, 3=Johansson, 4=Freeman, 5=McConaughey, 6=Hathaway
-- movieid: 1=Interstellar, 2=Inception, 3=Shutter Island, 4=Cloud Atlas, 5=Seven Pounds
INSERT INTO role (actorid, movieid, role) VALUES (5, 1, 'Cooper');
INSERT INTO role (actorid, movieid, role) VALUES (6, 1, 'Brand');
INSERT INTO role (actorid, movieid, role) VALUES (1, 2, 'Cobb');
INSERT INTO role (actorid, movieid, role) VALUES (1, 3, 'Teddy Daniels');
INSERT INTO role (actorid, movieid, role) VALUES (2, 4, 'Dr. Henry Goose');
INSERT INTO role (actorid, movieid, role) VALUES (2, 5, 'Ben Thomas');

-- Insertion des clients
INSERT INTO customer (name) VALUES ('Jean Dupont');
INSERT INTO customer (name) VALUES ('Marie Martin');
INSERT INTO customer (name) VALUES ('Pierre Durand');

-- Insertion des emprunts
-- customerid: 1=Jean Dupont, 2=Marie Martin, 3=Pierre Durand
-- movieid: 1=Interstellar, 2=Inception, 3=Shutter Island, 4=Cloud Atlas
INSERT INTO borrow (customerid, movieid, date, status)
VALUES (1, 1, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'EMPRUNTE');

INSERT INTO borrow (customerid, movieid, date, status)
VALUES (2, 2, DATE_SUB(CURDATE(), INTERVAL 10 DAY), 'RETOURNE');

INSERT INTO borrow (customerid, movieid, date, status)
VALUES (3, 3, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'EMPRUNTE');

INSERT INTO borrow (customerid, movieid, date, status)
VALUES (1, 4, DATE_SUB(CURDATE(), INTERVAL 15 DAY), 'RETOURNE');
