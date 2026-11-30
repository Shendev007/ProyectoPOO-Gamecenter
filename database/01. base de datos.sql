-- Sistema de gestión de alquileres GameCenter

CREATE DATABASE IF NOT EXISTS gamecenter
    CHARACTER SET utf8mb4;

USE gamecenter;

-- 1. USUARIOS

CREATE TABLE Usuario (
    id_usuario VARCHAR(10) NOT NULL,
    nombre_usuario VARCHAR(50) NOT NULL,
    clave_hash VARCHAR(255) NOT NULL,

    PRIMARY KEY (id_usuario),
    CONSTRAINT uq_usuario_nombre UNIQUE (nombre_usuario)
);

-- 2. CLIENTES

CREATE TABLE Cliente (
    id_cliente VARCHAR(10) NOT NULL,
    dni CHAR(8) NOT NULL,
    nombre_cliente VARCHAR(120) NOT NULL,
    telefono CHAR(9) NULL,
    nametag VARCHAR(30) NULL,

    PRIMARY KEY (id_cliente),
    CONSTRAINT uq_cliente_dni UNIQUE (dni),
    CONSTRAINT chk_cliente_dni
        CHECK (dni REGEXP '^[0-9]{8}$'),
    CONSTRAINT chk_cliente_nombre
        CHECK (CHAR_LENGTH(TRIM(nombre_cliente)) > 0),
    CONSTRAINT chk_cliente_telefono
        CHECK (telefono IS NULL OR telefono REGEXP '^9[0-9]{8}$')
);

-- 3. MEMBRESÍAS VIP

CREATE TABLE Membresia (
    id_membresia VARCHAR(10) NOT NULL,
    id_cliente VARCHAR(10) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_vencimiento DATE NOT NULL,
    porcentaje_descuento DECIMAL(5,2) NOT NULL,

    PRIMARY KEY (id_membresia),
    CONSTRAINT fk_membresia_cliente
        FOREIGN KEY (id_cliente) REFERENCES Cliente (id_cliente),
    CONSTRAINT chk_membresia_fechas
        CHECK (fecha_vencimiento >= fecha_inicio),
    CONSTRAINT chk_membresia_descuento
        CHECK (porcentaje_descuento > 0 AND porcentaje_descuento < 100)
);

-- 4. TIPOS DE MÁQUINA Y TARIFAS

CREATE TABLE TipoMaquina (
    id_tipo VARCHAR(10) NOT NULL,
    nombre_tipo VARCHAR(20) NOT NULL,
    tarifa_hora DECIMAL(10,2) NOT NULL,

    PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipomaquina_nombre UNIQUE (nombre_tipo),
    CONSTRAINT chk_tipomaquina_tarifa
        CHECK (tarifa_hora > 0)
);

-- 5. MÁQUINAS

CREATE TABLE Maquina (
    id_maquina VARCHAR(10) NOT NULL,
    id_tipo VARCHAR(10) NOT NULL,
    nombre_maquina VARCHAR(50) NOT NULL,
    estado_maquina VARCHAR(20) NOT NULL DEFAULT 'Habilitada',

    PRIMARY KEY (id_maquina),
    CONSTRAINT fk_maquina_tipo
        FOREIGN KEY (id_tipo) REFERENCES TipoMaquina (id_tipo),
    CONSTRAINT chk_maquina_estado
        CHECK (estado_maquina IN ('Habilitada', 'Mantenimiento', 'Retirada'))
);

-- 6. ALQUILERES

CREATE TABLE Alquiler (
    id_alquiler VARCHAR(10) NOT NULL,
    id_cliente VARCHAR(10) NOT NULL,
    id_maquina VARCHAR(10) NOT NULL,
    fecha_hora_inicio DATETIME NOT NULL,
    duracion INT NOT NULL,
    importe_pagado DECIMAL(10,2) NOT NULL,
    estado_alquiler VARCHAR(10) NOT NULL DEFAULT 'Activo',

    PRIMARY KEY (id_alquiler),
    CONSTRAINT fk_alquiler_cliente
        FOREIGN KEY (id_cliente) REFERENCES Cliente (id_cliente),
    CONSTRAINT fk_alquiler_maquina
        FOREIGN KEY (id_maquina) REFERENCES Maquina (id_maquina),
    CONSTRAINT chk_alquiler_duracion
        CHECK (duracion IN (30, 60, 120, 180, 240, 300, 360, 420, 480)),
    CONSTRAINT chk_alquiler_importe
        CHECK (importe_pagado > 0),
    CONSTRAINT chk_alquiler_estado
        CHECK (estado_alquiler IN ('Activo', 'Concluido'))
);

SHOW TABLES;