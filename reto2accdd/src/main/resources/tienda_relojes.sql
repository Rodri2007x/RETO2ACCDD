CREATE DATABASE IF NOT EXISTS tienda_relojes;
USE tienda_relojes;

CREATE TABLE IF NOT EXISTS categorias (
    id_categoria INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS productos (
    id INT PRIMARY KEY,
    referencia VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    id_categoria INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    imagen VARCHAR(100),
    FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria)
);

INSERT INTO categorias (nombre)
VALUES ('Sport'), ('Clásico');

INSERT INTO productos (id, referencia, nombre, descripcion, id_categoria, precio, stock, imagen)
VALUES
(101, 'RLX-001', 'Rolex Air-King', 'Esfera negra distintiva con escala de minutos.', 1, 7400.00, 5, 'air_king.avif'),
(102, 'RLX-002', 'Rolex Yacht-Master', 'Caja de oro amarillo con brazalete Oysterflex.', 1, 29300.00, 3, 'yacht_master.avif'),
(103, 'RLX-003', 'Rolex Deepsea', 'Reloj de buceo profesional resistente a la presión.', 1, 14400.00, 4, 'deepsea.avif'),
(104, 'RLX-004', 'Rolex Sea-Dweller', 'Combinación Oystersteel y oro amarillo.', 1, 17700.00, 2, 'sea_dweller.avif'),
(105, 'RLX-005', 'Cosmograph Daytona', 'Cronógrafo icónico en platino.', 1, 78200.00, 1, 'daytona.avif'),
(106, 'RLX-006', 'Oyster Perpetual', 'Estilo clásico y la forma más pura del diseño.', 2, 6100.00, 8, 'oyster_perpetual.avif'),
(107, 'RLX-007', 'Rolex Datejust', 'Bisel estriado de oro blanco.', 2, 10200.00, 6, 'datejust.avif'),
(108, 'RLX-008', 'Lady-Datejust', 'Diseño femenino en acero y oro.', 2, 12500.00, 4, 'lady_datejust.avif'),
(109, 'RLX-009', 'Rolex Day-Date', 'Fabricado en platino con ventana de día.', 2, 61500.00, 2, 'day_date.avif'),
(110, 'RLX-010', 'Rolex Land-Dweller', 'Diseño robusto en acero cepillado.', 2, 11300.00, 5, 'land_dweller.avif'),
(111, 'RLX-011', 'Rolex Submariner', 'El referente de los relojes de submarinismo.', 1, 9100.00, 7, 'submariner.avif'),
(112, 'RLX-012', 'Rolex GMT-Master II', 'Bisel cerámico bicolor para múltiples husos horarios.', 1, 10900.00, 3, 'gmt_master.avif');
