-- Script de inicialización para la base de datos TAMBO

CREATE DATABASE IF NOT EXISTS tambo;
USE tambo;

CREATE TABLE IF NOT EXISTS Usuario (
    ID_Usuario INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Email VARCHAR(100) NOT NULL UNIQUE,
    Contraseña VARCHAR(100) NOT NULL,
    Tipo_usuario VARCHAR(20) NOT NULL,
    Fecha_creacion DATE NOT NULL,
    Activo BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS Descuento (
    ID_Descuento INT AUTO_INCREMENT PRIMARY KEY,
    Rango_dias INT NOT NULL,
    Porcentaje DECIMAL(5,2) NOT NULL,
    Activo BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS Producto (
    ID_Producto INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL,
    Fecha_vencimiento DATE NOT NULL,
    Precio DECIMAL(10,2) NOT NULL,
    Precio_con_descuento DECIMAL(10,2),
    Fecha_actualizacion DATE NOT NULL,
    Cantidad INT NOT NULL,
    Descripcion VARCHAR(255),
    Marca VARCHAR(50),
    ID_Descuento INT,
    FOREIGN KEY (ID_Descuento) REFERENCES Descuento(ID_Descuento)
);

CREATE TABLE IF NOT EXISTS Alerta (
    ID_Alerta INT AUTO_INCREMENT PRIMARY KEY,
    Fecha TIMESTAMP NOT NULL,
    Mensaje VARCHAR(255) NOT NULL,
    Leida BOOLEAN NOT NULL,
    ID_Producto INT,
    ID_Usuario INT,
    FOREIGN KEY (ID_Producto) REFERENCES Producto(ID_Producto),
    FOREIGN KEY (ID_Usuario) REFERENCES Usuario(ID_Usuario)
);

CREATE TABLE IF NOT EXISTS Historial (
    ID_Historial INT AUTO_INCREMENT PRIMARY KEY,
    Tipo VARCHAR(50) NOT NULL,
    Fecha TIMESTAMP NOT NULL,
    Descripcion VARCHAR(255),
    ID_Usuario INT,
    FOREIGN KEY (ID_Usuario) REFERENCES Usuario(ID_Usuario)
);

-- Datos de ejemplo para Usuario
INSERT INTO Usuario (Nombre, Email, Contraseña, Tipo_usuario, Fecha_creacion, Activo) VALUES
('Administrador', 'admin@tambo.com', 'admin123', 'admin', CURRENT_DATE, TRUE),
('Vendedor', 'vendedor@tambo.com', 'vendedor123', 'vendedor', CURRENT_DATE, TRUE);

-- Datos de ejemplo para Descuento
INSERT INTO Descuento (Rango_dias, Porcentaje, Activo) VALUES
(5, 10.00, TRUE),
(3, 20.00, TRUE),
(1, 30.00, TRUE);

-- Datos de ejemplo para Producto
INSERT INTO Producto (Nombre, Fecha_vencimiento, Precio, Precio_con_descuento, Fecha_actualizacion, Cantidad, Descripcion, Marca, ID_Descuento) VALUES
('Leche Entera 1L', DATE_ADD(CURRENT_DATE, INTERVAL 2 DAY), 3.50, 3.15, CURRENT_DATE, 25, 'Leche fresca de vaca entera', 'Gloria', 1),
('Yogurt Natural 500g', DATE_ADD(CURRENT_DATE, INTERVAL 1 DAY), 2.80, 2.24, CURRENT_DATE, 15, 'Yogurt natural sin azúcar', 'Laive', 2),
('Queso Fresco 250g', DATE_ADD(CURRENT_DATE, INTERVAL 5 DAY), 4.20, 3.78, CURRENT_DATE, 30, 'Queso fresco de leche de vaca', 'Pura Vida', 1),
('Mantequilla 200g', DATE_ADD(CURRENT_DATE, INTERVAL 10 DAY), 5.50, 5.50, CURRENT_DATE, 20, 'Mantequilla sin sal', 'Gloria', NULL),
('Crema de Leche 250ml', DATE_ADD(CURRENT_DATE, INTERVAL 3 DAY), 3.20, 2.56, CURRENT_DATE, 18, 'Crema de leche para cocinar', 'Laive', 2),
('Leche Condensada 395g', DATE_ADD(CURRENT_DATE, INTERVAL 30 DAY), 4.80, 4.80, CURRENT_DATE, 40, 'Leche condensada azucarada', 'Gloria', NULL),
('Queso Edam 500g', DATE_ADD(CURRENT_DATE, INTERVAL 15 DAY), 8.90, 8.90, CURRENT_DATE, 12, 'Queso edam madurado', 'Pura Vida', NULL),
('Yogurt de Fresa 400g', DATE_ADD(CURRENT_DATE, INTERVAL 4 DAY), 3.10, 2.48, CURRENT_DATE, 22, 'Yogurt con sabor a fresa', 'Laive', 2),
('Leche Deslactosada 1L', DATE_ADD(CURRENT_DATE, INTERVAL 7 DAY), 4.00, 4.00, CURRENT_DATE, 15, 'Leche sin lactosa', 'Gloria', NULL),
('Queso Mozzarella 300g', DATE_ADD(CURRENT_DATE, INTERVAL 6 DAY), 6.50, 5.85, CURRENT_DATE, 8, 'Queso mozzarella para pizza', 'Pura Vida', 1);

-- Datos de ejemplo para Alerta
INSERT INTO Alerta (Fecha, Mensaje, Leida, ID_Producto, ID_Usuario) VALUES
(NOW(), 'Producto "Yogurt Natural 500g" por vencer en 1 día. Descuento aplicado: 20%', FALSE, 2, 1),
(NOW() - INTERVAL 2 HOUR, 'Producto "Leche Entera 1L" por vencer en 2 días. Descuento aplicado: 10%', FALSE, 1, 1),
(NOW() - INTERVAL 1 DAY, 'Producto "Crema de Leche 250ml" por vencer en 3 días. Descuento aplicado: 20%', TRUE, 5, 2),
(NOW() - INTERVAL 3 HOUR, 'Producto "Queso Fresco 250g" por vencer en 5 días. Descuento aplicado: 10%', FALSE, 3, 1),
(NOW() - INTERVAL 6 HOUR, 'Producto "Yogurt de Fresa 400g" por vencer en 4 días. Descuento aplicado: 20%', FALSE, 8, 2);

-- Datos de ejemplo para Historial
INSERT INTO Historial (Tipo, Fecha, Descripcion, ID_Usuario) VALUES
('ALERTA_DESCUENTO', NOW(), 'Producto "Yogurt Natural 500g" por vencer en 1 día. Descuento aplicado: 20%', 1),
('ALERTA_DESCUENTO', NOW() - INTERVAL 2 HOUR, 'Producto "Leche Entera 1L" por vencer en 2 días. Descuento aplicado: 10%', 1),
('ALERTA_DESCUENTO', NOW() - INTERVAL 1 DAY, 'Producto "Crema de Leche 250ml" por vencer en 3 días. Descuento aplicado: 20%', 2),
('CONFIGURACION', NOW() - INTERVAL 5 HOUR, 'Parámetros del sistema actualizados: Días de alerta: 5, Precio mínimo: 1.0', 1),
('ALERTA_DESCUENTO', NOW() - INTERVAL 3 HOUR, 'Producto "Queso Fresco 250g" por vencer en 5 días. Descuento aplicado: 10%', 1),
('LOGIN', NOW() - INTERVAL 1 HOUR, 'Usuario admin@tambo.com inició sesión', 1),
('LOGOUT', NOW() - INTERVAL 30 MINUTE, 'Usuario vendedor@tambo.com cerró sesión', 2),
('ALERTA_DESCUENTO', NOW() - INTERVAL 6 HOUR, 'Producto "Yogurt de Fresa 400g" por vencer en 4 días. Descuento aplicado: 20%', 2),
('CONFIGURACION', NOW() - INTERVAL 2 DAY, 'Nuevo descuento agregado: 30% para productos que vencen en 1 día', 1),
('LOGIN', NOW() - INTERVAL 15 MINUTE, 'Usuario vendedor@tambo.com inició sesión', 2); 