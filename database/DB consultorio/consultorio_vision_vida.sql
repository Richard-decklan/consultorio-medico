CREATE DATABASE consultorio_vision_vida;	
SHOW DATABASES;
USE consultorio_vision_vida;
-- Para nuestra primer tabla se va a crear un login en el cual se va a distribuir los usuarios
CREATE TABLE rol (
  id_rol INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL UNIQUE
);
INSERT INTO rol (nombre) VALUES
('Administrador'),
('Medico'),
('Recepcionista');
-- En esta tabla se va a realizar el ingreso al sistema del usuario, el rol permite controlar permisos del sistema
CREATE TABLE usuario (
  id_usuario INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  correo VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  id_rol INT NOT NULL,
  estado ENUM('Activo','Inactivo') DEFAULT 'Activo',
  fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (id_rol) 
    REFERENCES rol(id_rol)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);
-- Creamos la tabla para el registro del medico
CREATE TABLE medico (
  id_medico INT AUTO_INCREMENT PRIMARY KEY,
  id_usuario INT NOT NULL UNIQUE,  -- Relación 1 a 1 obligatoria
  nombre VARCHAR(100) NOT NULL,
  documento VARCHAR(50) NOT NULL UNIQUE,
  telefono VARCHAR(20),
  email VARCHAR(150) UNIQUE,

  FOREIGN KEY (id_usuario) 
    REFERENCES usuario(id_usuario)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
);
-- Nos va a permitir controlar el horario de atención bajo la disponibilidad de la Doctora
CREATE TABLE horario_medico (
  id_horario INT AUTO_INCREMENT PRIMARY KEY,
  id_medico INT NOT NULL,
  dia_semana ENUM('Lunes','Martes','Miercoles','Jueves','Viernes','Sabado','Domingo') NOT NULL,
  hora_inicio TIME NOT NULL,
  hora_fin TIME NOT NULL,
  estado ENUM('Activo','Inactivo') DEFAULT 'Activo',

  FOREIGN KEY (id_medico)
    REFERENCES medico(id_medico)
    ON DELETE CASCADE
    ON UPDATE CASCADE,

  CONSTRAINT chk_horas CHECK (hora_fin > hora_inicio)
);
-- Las recepcionistas contarán con su propio usuario para acceder al sistema, se llevará el registro de las citas que agenden y más
CREATE TABLE recepcionista (
  id_recepcionista INT AUTO_INCREMENT PRIMARY KEY,
  id_usuario INT UNIQUE,
  nombre VARCHAR(100) NOT NULL,
  documento VARCHAR(50) NOT NULL UNIQUE,
  telefono VARCHAR(20),
  email VARCHAR(150) UNIQUE,
  fecha_ingreso DATETIME DEFAULT CURRENT_TIMESTAMP, -- Fecha de creación
  fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Última modificación

  FOREIGN KEY (id_usuario) 
    REFERENCES usuario(id_usuario)
    ON DELETE SET NULL
    ON UPDATE CASCADE
);
-- Existen campos que pueden considerarse nullos dado que existirán pacientes que no hagan uso de email por ejemplo
CREATE TABLE paciente (
  id_paciente INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  apellido VARCHAR(100) NOT NULL,
  tipo_documento ENUM('CC', 'TI', 'CE', 'PAS') NOT NULL,
  numero_documento VARCHAR(20) NOT NULL UNIQUE,
  telefono VARCHAR(15),
  email VARCHAR(100) UNIQUE NULL,
  direccion VARCHAR(100),
  sexo ENUM('Masculino', 'Femenino', 'Otro'),
  rh ENUM('A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'),
  estado_civil ENUM('Soltero', 'Casado', 'Divorciado', 'Viudo', 'Union Libre'),
  ciudad VARCHAR(50),
  departamento VARCHAR(50),
  pais VARCHAR(50) DEFAULT 'Colombia',
  ocupacion VARCHAR(50),
  fecha_nacimiento DATE NOT NULL,
  lugar_nacimiento VARCHAR(50),
  nombre_emergencia VARCHAR(100),
  numero_emergencia VARCHAR(15),
  parentesco VARCHAR(50),
  fecha_registro DATETIME DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
-- será el centro de todo, conectará a pacientes con médicos y el acceso a posterior valoración por medio del agendamiento previo por la recepcionista
-- ¡¡¡Pendiente modificar el CHECK en JAVA para que no haya solapamientos en registros con horas cruzadas!!!
CREATE TABLE cita (
  id_cita INT AUTO_INCREMENT PRIMARY KEY,
  id_paciente INT NOT NULL,
  id_medico INT NOT NULL,
  id_recepcionista INT NOT NULL,
  id_horario INT,
  fecha DATE NOT NULL,
  hora TIME NOT NULL,
  motivo TEXT,
  estado ENUM('Agendada','Confirmada','Atendida','Cancelada') 
         DEFAULT 'Agendada',
  fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

       

  -- Evitará duplicidad en la cita para el mismo médico en misma fecha y hora
  CONSTRAINT unique_cita_medico UNIQUE (id_medico, fecha, hora),

  -- Claves foráneas 
  FOREIGN KEY (id_paciente) 
    REFERENCES paciente(id_paciente)
    ON DELETE CASCADE
    ON UPDATE CASCADE,

  FOREIGN KEY (id_medico) 
    REFERENCES medico(id_medico)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,

  FOREIGN KEY (id_recepcionista) 
    REFERENCES recepcionista(id_recepcionista)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
    
  FOREIGN KEY (id_horario)
    REFERENCES horario_medico(id_horario)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
    
);
-- estarán ligados a la valoración médica junto con tratamientos
CREATE TABLE examenes (
  id_examen INT AUTO_INCREMENT PRIMARY KEY,
  id_paciente INT NOT NULL,
  tipo_examen VARCHAR(50) NOT NULL,
  resultado TEXT,
  fecha DATE NOT NULL,
  fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  FOREIGN KEY (id_paciente) 
    REFERENCES paciente(id_paciente)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);
CREATE TABLE tratamientos (
  id_tratamiento INT AUTO_INCREMENT PRIMARY KEY,
  id_paciente INT NOT NULL,
  descripcion TEXT NOT NULL,
  tipo ENUM('medicamento','lentes','cirugia') NOT NULL,
  fecha DATE NOT NULL,
  fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  FOREIGN KEY (id_paciente) 
    REFERENCES paciente(id_paciente)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);
-- también será parte importante ya que tendrá un enlace significativo y guardaremos acá información muy importante que debe ser reservada
CREATE TABLE historia_clinica (
  id_historia INT AUTO_INCREMENT PRIMARY KEY,
  paciente_id INT NOT NULL,
  id_cita INT NOT NULL, -- Relación directa con la cita
  fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  resumen TEXT,
  diagnostico VARCHAR(255),
  receta TEXT,
  atendido_por_medico_id INT NOT NULL,

  FOREIGN KEY (paciente_id) 
    REFERENCES paciente(id_paciente)
    ON DELETE CASCADE
    ON UPDATE CASCADE,

  FOREIGN KEY (id_cita)
    REFERENCES cita(id_cita)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,

  FOREIGN KEY (atendido_por_medico_id) 
    REFERENCES medico(id_medico)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
);







