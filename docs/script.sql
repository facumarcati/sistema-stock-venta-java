CREATE DATABASE IF NOT EXISTS `sistema_stock_venta`;
USE `sistema_stock_venta`;

CREATE TABLE Clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    Dni VARCHAR(20) NOT NULL UNIQUE,
    Nombre VARCHAR(100) NOT NULL,
    Apellido VARCHAR(100) NOT NULL,
    Email VARCHAR(150) UNIQUE
);

CREATE TABLE Productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(150) NOT NULL,
    Precio DOUBLE NOT NULL,
    Stock INT NOT NULL
);

CREATE TABLE Comprobantes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ClienteID BIGINT NOT NULL,
    Fecha DATETIME NOT NULL,
    Total DOUBLE NOT NULL,
    CantidadProductos INT NOT NULL,

    CONSTRAINT fk_comprobante_cliente
        FOREIGN KEY (ClienteID)
        REFERENCES Clientes(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

CREATE TABLE LineasComprobante (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ComprobanteID BIGINT NOT NULL,
    ProductoID BIGINT NOT NULL,
    Cantidad INT NOT NULL,
    PrecioUnitario DOUBLE NOT NULL,

    CONSTRAINT fk_linea_comprobante
        FOREIGN KEY (ComprobanteID)
        REFERENCES Comprobantes(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_linea_producto
        FOREIGN KEY (ProductoID)
        REFERENCES Productos(id)
        ON UPDATE CASCADE
);

USE `sistema_stock_venta`;

INSERT INTO Clientes (Dni, Nombre, Apellido, Email) VALUES
('31574004', 'Facundo', 'Marcati', 'facu@gmail.com'),
('40221811', 'Agustina', 'Perez', 'agusp@gmail.com'),
('28911222', 'Carlos', 'Lopez', 'carlos.lopez@gmail.com'),
('37700123', 'Mariana', 'Diaz', 'mariana_d@hotmail.com');

INSERT INTO Productos (Nombre, Precio, Stock) VALUES
('Harina 000', 1200, 50),
('Aceite Girasol 1L', 3500, 20),
('Yerba Mate 1kg', 4200, 35),
('Fideos Spaghetti', 900, 80),
('Azúcar 1kg', 1100, 60);

INSERT INTO Comprobantes (ClienteID, Fecha, Total, CantidadProductos) VALUES
(1, NOW(), 7100, 4),
(2, NOW(), 4600, 3),
(3, NOW(), 9000, 5);

INSERT INTO LineasComprobante (ComprobanteID, ProductoID, Cantidad, PrecioUnitario) VALUES
(1, 1, 2, 1200),   
(1, 3, 1, 4200),   
(1, 5, 1, 1100);

INSERT INTO LineasComprobante (ComprobanteID, ProductoID, Cantidad, PrecioUnitario) VALUES
(2, 4, 2, 900),
(2, 1, 1, 1200);

INSERT INTO LineasComprobante (ComprobanteID, ProductoID, Cantidad, PrecioUnitario) VALUES
(3, 2, 1, 3500),
(3, 3, 1, 4200),
(3, 5, 2, 1100),
(3, 4, 1, 900);
