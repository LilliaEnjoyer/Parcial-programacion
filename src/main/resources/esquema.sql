CREATE DATABASE IF NOT EXISTS lablibre CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lablibre;

CREATE TABLE IF NOT EXISTS prestamos (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(30) NOT NULL,
    codigo VARCHAR(191) NOT NULL,
    nombre VARCHAR(255) NOT NULL,
    documento VARCHAR(100) NOT NULL,
    inicio DATE NOT NULL,
    limite DATE NOT NULL,
    devolucion DATE NULL,
    valor DECIMAL(15,2) NOT NULL,
    componentes INT NOT NULL,
    faltantes INT NOT NULL,
    politica VARCHAR(80) NOT NULL,
    codigo_activo VARCHAR(191) GENERATED ALWAYS AS
        (CASE WHEN devolucion IS NULL THEN codigo ELSE NULL END) STORED,
    UNIQUE KEY material_activo (codigo_activo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
