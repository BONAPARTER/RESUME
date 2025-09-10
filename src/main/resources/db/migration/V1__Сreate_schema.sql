Create schema if not exists public;

CREATE TABLE IF NOT EXISTS Employees(
    id BIGSERIAL PRIMARY KEY,
    firstName VARCHAR(30),
    lastName VARCHAR(30),
    email VARCHAR(30),
    number VARCHAR(30),
    nickTelegram VARCHAR(30),
    image TEXT,
    english_level INT 
);

CREATE TABLE IF NOT EXISTS Skills(
    id BIGSERIAL PRIMARY KEY,
    skill INT NOT NULL,
    id_employee BIGINT NOT NULL,
    FOREIGN KEY (id_employee) REFERENCES Employees (id)
);

CREATE TABLE IF NOT EXISTS Education(
    id BIGSERIAL PRIMARY KEY,
    startYear INT NOT NULL,
    endYear INT NOT NULL,
    nameSchool VARCHAR(50) NOT NULL,
    nameSpecialty VARCHAR(30) NOT NULL,
    id_employee BIGINT NOT NULL,
    FOREIGN KEY (id_employee) REFERENCES Employees (id)
);

CREATE TABLE IF NOT EXISTS Projects(
    id BIGSERIAL PRIMARY KEY,
    project_name VARCHAR(256) NOT NULL,
    project_description VARCHAR(256) NOT NULL,
    id_employee BIGINT NOT NULL,
    FOREIGN KEY (id_employee) REFERENCES Employees (id)
);

CREATE TABLE IF NOT EXISTS Tasks(
    id BIGSERIAL PRIMARY KEY,
    task VARCHAR(256) NOT NULL,
    id_project BIGINT NOT NULL,
    FOREIGN KEY (id_project) REFERENCES Projects (id)
);