DROP DATABASE IF EXISTS patitas_felices;
CREATE DATABASE patitas_felices CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE patitas_felices;

CREATE TABLE tutor (
    rut VARCHAR(9) PRIMARY KEY,
    nombre_tutor VARCHAR(100) NOT NULL,
    telefono INT NOT NULL,
    cantidad_mascotas INT NOT NULL DEFAULT 0
);

CREATE TABLE mascota (
    cod_ficha VARCHAR(20) PRIMARY KEY,
    tipo_mascota INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    peso DOUBLE NOT NULL,
    estado VARCHAR(50) NOT NULL,
    rut_tutor VARCHAR(9) NOT NULL,
    raza VARCHAR(80) NULL,
    tamanio VARCHAR(30) NULL,
    tipo_pelaje VARCHAR(30) NULL,
    chip BOOLEAN NULL,
    especie VARCHAR(80) NULL,
    CONSTRAINT fk_mascota_tutor FOREIGN KEY (rut_tutor) REFERENCES tutor(rut)
);

INSERT INTO tutor (rut, nombre_tutor, telefono, cantidad_mascotas) VALUES
('184567892', 'Camila Rojas', 987654321, 2),
('19234567K', 'Matías Valenzuela', 912345678, 1);

INSERT INTO mascota (cod_ficha, tipo_mascota, nombre, edad, peso, estado, rut_tutor, raza, tamanio, tipo_pelaje, chip, especie) VALUES
('VET1000', 1, 'Toby', 3, 14.5, 'En tratamiento', '184567892', 'Quiltro', 'Mediano', NULL, NULL, NULL),
('VET1001', 2, 'Michi', 2, 4.2, 'Ingresado', '184567892', NULL, NULL, 'Corto', TRUE, NULL),
('VET1002', 3, 'Rango', 1, 0.35, 'De alta', '19234567K', NULL, NULL, NULL, NULL, 'Reptil');