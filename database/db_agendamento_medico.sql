create database if not exists agendamento_medico;

use agendamento_medico;

-- Tabela de médicos
create table if not exists Medicos (
	id int auto_increment primary key,
    nome varchar(100),
    sobrenome varchar(500),
	especialidade varchar(100)
);

insert into Medicos (nome, sobrenome, especialidade) 
values 
('Ana', 'Beatriz Fontes', 'Cardiologia'),
('Carlos', 'Eduardo Moreira', 'Ortopedia'),
('Gabriela', 'Neves Toledo', 'Dermatologia');

-- Tabela de horarios
create table if not exists Agenda (
	id int auto_increment primary key,
    id_medico int not null, foreign key (id_medico) references medicos(id),
    datas date not null,
    horarios time not null,
    disponivel boolean default true
);

-- Disponibilidade da Dra. Ana (ID 1)
INSERT INTO Agenda (id_medico, datas, horarios, disponivel) 
VALUES
(1, '2026-06-26', '08:00:00', TRUE),
(1, '2026-06-26', '09:30:00', FALSE),
(1, '2026-06-26', '11:00:00', TRUE),
(1, '2026-06-29', '08:00:00', TRUE),
(1, '2026-06-29', '09:30:00', TRUE),
(1, '2026-06-29', '11:00:00', TRUE),
(1, '2026-06-30', '08:00:00', TRUE),
(1, '2026-06-30', '09:30:00', TRUE),
(1, '2026-06-30', '11:00:00', TRUE);

-- Disponibilidade do Dr. Carlos (ID 2)
INSERT INTO Agenda (id_medico, datas, horarios, disponivel)
VALUES
(2, '2026-06-26', '08:00:00', FALSE),
(2, '2026-06-26', '09:30:00', TRUE),
(2, '2026-06-26', '11:00:00', TRUE),
(2, '2026-06-29', '08:00:00', TRUE),
(2, '2026-06-29', '09:30:00', TRUE),
(2, '2026-06-29', '11:00:00', TRUE),
(2, '2026-06-30', '08:00:00', TRUE),
(2, '2026-06-30', '09:30:00', TRUE),
(2, '2026-06-30', '11:00:00', TRUE);

-- Disponibilidade da Dra. Gabriela (ID 3)
INSERT INTO Agenda (id_medico, datas, horarios, disponivel) VALUES
(3, '2026-06-26', '08:00:00', TRUE),
(3, '2026-06-26', '09:30:00', TRUE),
(3, '2026-06-26', '11:00:00', TRUE),
(3, '2026-06-29', '08:00:00', TRUE),
(3, '2026-06-29', '09:30:00', TRUE),
(3, '2026-06-29', '11:00:00', TRUE),
(3, '2026-06-30', '08:00:00', TRUE),
(3, '2026-06-30', '09:30:00', TRUE),
(3, '2026-06-30', '11:00:00', TRUE);

-- Tabela de pacientes
create table if not exists Pacientes (
	cpf varchar(11) primary key,
    nome varchar(100),
    sobrenomes varchar(500)
);

insert into Pacientes (cpf, nome, sobrenomes)
values
('42981530722', 'Thiago', 'Silva Medeiros'),
('10564278951', 'Mariana', 'Costa Albuquerque'),
('83105426614', 'Rodrigo', 'Alves Fontes'),
('25739160488', 'Beatriz', 'Souza Guimarães');


