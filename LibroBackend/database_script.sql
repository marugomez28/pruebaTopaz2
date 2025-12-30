IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'LibrosDb')
BEGIN
    CREATE DATABASE LibrosDb;
END
GO

USE LibrosDb;
GO

IF NOT EXISTS (SELECT * FROM sysobjects WHERE name = 'libros' and xrtype='U')
BEGIN
CREATE TABLE libros(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL UNIQUE,
    descripcion VARCHAR(300),
    autor VARCHAR(150),
    fecha_publicacion DATE,
    numero_ejemplares INT,
    costo DECIMAL(10, 4)
);
END
GO

INSERT INTO libros(nombre, descripcion, autor, fecha_publicacion, numero_ejemplares, costo)
VALUES
('Clean Code', 'Manual de estilo para desarrollo ágil', 'Robert C. Martin', '2021-08-01', 20, 120.0000);
GO