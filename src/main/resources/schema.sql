DROP TABLE IF EXISTS PERSONS;

CREATE TABLE PERSONS (
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    phone_number VARCHAR(20),
    city_of_living VARCHAR(255),
    PRIMARY KEY (name, surname, age)
);

INSERT INTO PERSONS (name, surname, age, phone_number, city_of_living) VALUES ('Ivan', 'Ivanov', 30, '89001112233', 'MOSCOW');
INSERT INTO PERSONS (name, surname, age, phone_number, city_of_living) VALUES ('Petr', 'Petrov', 25, '89004445566', 'SAMARA');
INSERT INTO PERSONS (name, surname, age, phone_number, city_of_living) VALUES ('Anna', 'Sidorova', 35, '89007778899', 'MOSCOW');
