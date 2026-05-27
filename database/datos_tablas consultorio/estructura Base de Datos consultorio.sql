CREATE DATABASE consultorio_vv;
USE consultorio_vv;
-- Tabla paciente
CREATE TABLE paciente (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  tipo_documento ENUM('CC', 'TI', 'CE', 'PAS') NOT NULL,
  numero_documento varchar(50),
  telefono VARCHAR(20),
  email VARCHAR(150),
  direccion VARCHAR(150),
  sexo ENUM('Masculino', 'Femenino', 'Otro'),
  rh ENUM('A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'),
  estado_civil ENUM('Soltero', 'Casado', 'Divorciado', 'Viudo', 'Union Libre'),
  ciudad VARCHAR(50),
  departamento VARCHAR(50),
  pais VARCHAR(50),
  ocupacion VARCHAR(50),
  fecha_nacimiento DATE,
  lugar_nacimiento VARCHAR(50),
  nombre_emergencia VARCHAR(100),
  numero_emergencia VARCHAR(15),
  parentezco VARCHAR(50)
);
-- Tabla medico
CREATE TABLE medico (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  documento VARCHAR(50) UNIQUE,
  telefono VARCHAR(20),
  email VARCHAR(150)
);
-- Tabla recepcionista
CREATE TABLE recepcionista (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  documento VARCHAR(50) UNIQUE,
  telefono VARCHAR(20),
  email VARCHAR(150)
);
-- Tabla cita
CREATE TABLE cita (
  id INT AUTO_INCREMENT PRIMARY KEY,
  paciente_id INT NOT NULL,
  medico_id INT NOT NULL,
  recepcionista_id INT NOT NULL,
  fecha_hora DATETIME NOT NULL,
  motivo VARCHAR(255),
  estado ENUM('Agendada','Confirmada','Atendida','Cancelada') DEFAULT 'Agendada',
  FOREIGN KEY (paciente_id) REFERENCES paciente(id),
  FOREIGN KEY (medico_id) REFERENCES medico(id),
  FOREIGN KEY (recepcionista_id) REFERENCES recepcionista(id)
);
-- Tabla historia clinica (1 paciente -> muchas historias/entradas)
CREATE TABLE historia_clinica (
  id INT AUTO_INCREMENT PRIMARY KEY,
  paciente_id INT NOT NULL,
  fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  resumen TEXT,
  diagnostico VARCHAR(255),
  receta TEXT,
  atendido_por_medico_id INT,
  FOREIGN KEY (paciente_id) REFERENCES paciente(id),
  FOREIGN KEY (atendido_por_medico_id) REFERENCES medico(id)
);

-- Índices 
CREATE INDEX idx_cita_fecha ON cita(fecha_hora);
CREATE INDEX idx_paciente_documento ON paciente(numero_documento);
