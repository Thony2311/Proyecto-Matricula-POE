/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  USER010
 * Created: 22/05/2024
 */

INSERT INTO matricula.asignatura (`CODIGO`, `CREDITOS`, `INTENSIDAD`, `NOMBRE`) 
	VALUES ('362941Q', 2, 6, 'Algebra Lineal');

INSERT INTO matricula.asignatura (`CODIGO`, `CREDITOS`, `INTENSIDAD`, `NOMBRE`) 
	VALUES ('738905F', 2, 6, 'Introduccion a la Programacion');

INSERT INTO matricula.asignatura (`CODIGO`, `CREDITOS`, `INTENSIDAD`, `NOMBRE`) 
	VALUES ('364785M', 3, 9, 'Historia Antigua');

INSERT INTO matricula.asignatura (`CODIGO`, `CREDITOS`, `INTENSIDAD`, `NOMBRE`) 
	VALUES ('351829Y', 4, 12, 'Quimica Industrial');

INSERT INTO matricula.asignatura (`CODIGO`, `CREDITOS`, `INTENSIDAD`, `NOMBRE`) 
	VALUES ('369815N', 4, 12, 'Fisica II');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Sinisterra', 'FEMENINO', 'Sara', 1114309213, 'Ingeniero civil');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Martinez', 'NO_ESPECIFICADO', 'Paco', 1354390213, 'Biologo');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Franco', 'MASCULINO', 'Cristian', 1235290182, 'Fotografia');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Alzate', 'MASCULINO', 'Anthony', 1112390456, 'Teologia');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Ruiz', 'FEMENINO', 'Estefany', 1115333182, 'Geologia');

INSERT INTO matricula.docente (`APELLIDOS`, `GENERO`, `NOMBRES`, `NUIP`, `PROFESION`) 
	VALUES ('Luna', 'MASCULINO', 'Cristhian', 1117890546, 'Enfermero');

INSERT INTO matricula.programa (`CODIGO`, `NOMBRE`) 
	VALUES (2724, 'Tecnologia en Desarrollo de Software');

INSERT INTO matricula.programa (`CODIGO`, `NOMBRE`) 
	VALUES (3751, 'Ingenieria Industrial');

INSERT INTO matricula.programa (`CODIGO`, `NOMBRE`) 
	VALUES (3461, 'Psicologia');

INSERT INTO matricula.periodo (`ANIOFINALIZA`, `ANIOINICIA`, `MESFINALIZA`, `MESINICIA`) 
	VALUES (2025, 2025, 11, 7);

INSERT INTO matricula.periodo (`ANIOFINALIZA`, `ANIOINICIA`, `MESFINALIZA`, `MESINICIA`) 
	VALUES (2024, 2024, 6, 1);

