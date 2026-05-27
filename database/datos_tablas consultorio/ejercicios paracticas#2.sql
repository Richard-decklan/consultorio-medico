create database otroconsultorio;
show databases;
USE otroconsultorio;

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
('Daniela Calderón','25','Jenesano'),
('Felipe Melo', '17', 'Paipa'),
('Gabriela Arriaga', '22', 'Floresta');
INSERT INTO Citas (id_paciente, fecha, especialidad, estado)
VALUES 
(1, '2026-02-20', 'Pediatría', 'pendiente'),
(2, '2026-02-22', 'Dermatología', 'confirmada'),
(3, '2026-02-25', 'Oftalmología', 'pendiente'),
(4, '2026-02-25', 'Pediatría', 'cancelada'),
(5, '2026-02-26', 'Dermatología', 'confirmada'),
(6, '2026-02-27', 'Oftalmología', 'pendiente');

SELECT * FROM Pacientes p 
LEFT JOIN Citas c 
ON p.id_paciente = c.id_paciente;
-- Obtén los nombres de los pacientes que no tienen ninguna cita registrada.
SELECT nombre FROM Pacientes p 
LEFT JOIN Citas c 
ON p.id_paciente = c.id_paciente
WHERE c.id_cita IS NULL;

-- Muestra todas las citas cuya fecha sea mayor a la fecha actual (CURDATE()), junto con el nombre del paciente.
SELECT p.nombre, c.fecha FROM Pacientes p
INNER JOIN Citas c on p.id_paciente = c.id_paciente
WHERE c.fecha > CURDATE()
ORDER BY c.fecha ASC;

-- Encuentra el paciente más joven que tenga al menos una cita confirmada.
SELECT p.nombre, p.edad, c.estado From Pacientes p
LEFT JOIN Citas c on p.id_paciente = c.id_paciente
WHERE c.estado = 'confirmada' ORDER BY edad ASC LIMIT 1 ;

-- Muestra por cada ciudad el número de pacientes que tienen al menos una cita pendiente.
SELECT p.ciudad, COUNT(*) AS citas_pendiente
FROM Pacientes p 
INNER JOIN Citas c on p.id_paciente = c.id_paciente
WHERE c.estado = 'pendiente'
GROUP BY p.ciudad;
SELECT p.ciudad, COUNT(DISTINCT p.id_paciente) AS pacientes_con_pendientes
FROM Pacientes p 
INNER JOIN Citas c ON p.id_paciente = c.id_paciente
WHERE c.estado = 'confirmada'
GROUP BY p.ciudad;
SELECT p.ciudad,
       COUNT(CASE WHEN c.estado = 'pendiente' THEN 1 END) AS citas_pendiente
FROM Pacientes p
LEFT JOIN Citas c ON p.id_paciente = c.id_paciente
GROUP BY p.ciudad;
select * from citas;