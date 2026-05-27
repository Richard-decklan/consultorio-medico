create database consultorio;
show databases;
USE consultorio;

-- Tabla de pacientes
CREATE TABLE Pacientes (
    id_paciente INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    edad INT,
    ciudad VARCHAR(50)
);

-- Tabla de citas médicas
CREATE TABLE Citas (
    id_cita INT PRIMARY KEY AUTO_INCREMENT,
    id_paciente INT,
    fecha DATE,
    especialidad VARCHAR(50),
    estado VARCHAR(20),
    FOREIGN KEY (id_paciente) REFERENCES Pacientes(id_paciente)
);
INSERT INTO Pacientes (nombre,edad,ciudad) VALUES 
('Gerardo Bedoya','23','Belén'),
('Fabrizio Romano','35','Sogamoso'),
('Angie Benitez','19','Tibasosa'),
('Miguel Salgado','56','Duitama'),
('Fanny López','47','Duitama'),
('Daniela Calderón','25','Jenesano')
;
INSERT INTO Citas (id_paciente, fecha, especialidad, estado)
VALUES 
(1, '2026-02-20', 'Pediatría', 'pendiente'),
(2, '2026-02-22', 'Dermatología', 'confirmada'),
(3, '2026-02-25', 'Oftalmología', 'pendiente'),
(4, '2026-02-25', 'Pediatría', 'cancelada'),
(5, '2026-02-26', 'Dermatología', 'confirmada'),
(6, '2026-02-27', 'Oftalmología', 'pendiente');

-- Obtén el nombre y la edad de los pacientes que viven en "Duitama" y tienen más de 50 años.
SELECT * FROM Pacientes WHERE ciudad = 'Duitama' and edad >= 50;

-- - Muestra todas las citas junto con el nombre del paciente, incluso si el paciente no tiene citas.
SELECT * 
FROM Pacientes 
LEFT JOIN Citas 
ON Pacientes.id_paciente = Citas.id_paciente;

-- - Cambia el estado de todas las citas de la especialidad "Cardiología" que estén en estado "pendiente" a "confirmada".
UPDATE Citas
SET estado = 'confirmada'
WHERE especialidad = 'Oftalmología' AND estado = 'pendiente';
SELECT * FROM Citas;

-- Elimina todas las citas que ya pasaron (fecha menor a la fecha actual).
DELETE FROM Citas 
WHERE fecha < '2026-02-26' AND id_cita > 0;
SELECT * FROM Citas;


INSERT INTO Citas (id_paciente, fecha, especialidad, estado)
VALUES 
(1, '2026-02-20', 'Pediatría', 'pendiente'),
(2, '2026-02-22', 'Dermatología', 'confirmada'),
(3, '2026-02-25', 'Oftalmología', 'pendiente'),
(4, '2026-02-25', 'Pediatría', 'cancelada');
-- Obtén el número de citas por especialidad, ordenado de mayor a menor.
SELECT especialidad, COUNT(*) AS total_citas
FROM Citas
GROUP BY especialidad
ORDER BY total_citas DESC;
SELECT especialidad,
    COUNT(*) AS total_citas,
    COUNT(CASE WHEN estado = 'pendiente' THEN 1 END) AS citas_pendientes
FROM Citas
GROUP BY especialidad
ORDER BY total_citas DESC;
-- - COUNT(*) → cuenta todas las citas de esa especialidad.
-- COUNT(CASE WHEN estado = 'pendiente' THEN 1 END) → cuenta únicamente las filas donde el estado es "pendiente".
-- GROUP BY especialidad → agrupa los resultados por cada especialidad.
-- ORDER BY total_citas DESC → ordena de mayor a menor según el total de citas.

SELECT * FROM Citas;
