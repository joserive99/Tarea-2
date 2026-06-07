CREATE DATABASE Empresa;

USE Empresa;

SELECT * FROM empleados;

CREATE TABLE empleados (
  Id int auto_increment PRIMARY KEY,
  Nombre varchar(50) NOT NULL,
  Departamento varchar(50)
);
INSERT INTO empleados (Nombre, Departamento)
VALUES ('Jose Corea', 'Finanzas');