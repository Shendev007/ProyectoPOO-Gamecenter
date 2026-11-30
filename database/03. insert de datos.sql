-- Insert de datos

USE gamecenter;

START TRANSACTION;
-- 0. USUARIOS

INSERT INTO Usuario (nombre_usuario, clave_hash)
VALUES
    ('utp', '123'),
    ('encargado02', 'TurnoTarde82'),
    ('encargado03', 'GameCentro35');

-- 1. TIPOS DE MÁQUINA
-- Tarifas por hora en soles.

INSERT INTO TipoMaquina (nombre_tipo, tarifa_hora)
VALUES
    ('Computadora',      4.00),  -- T0001
    ('Consola', 6.00);  -- T0002

-- 2. MÁQUINAS

INSERT INTO Maquina (id_tipo, nombre_maquina, estado_maquina)
VALUES
    ('T0001', 'PC-01',      'Habilitada'),     -- M0001
    ('T0001', 'PC-02',      'Habilitada'),     -- M0002
    ('T0001', 'PC-03',      'Habilitada'),     -- M0003
    ('T0002', 'Consola-01', 'Habilitada'),     -- M0004
    ('T0002', 'Consola-02', 'Habilitada'),     -- M0005
    ('T0001', 'PC-04',      'Mantenimiento');  -- M0006

-- 3. CLIENTES DE PRUEBA

INSERT INTO Cliente (dni, nombre_cliente, telefono, nametag)
VALUES
    ('71000001', 'Lucía Ramos',   '910000001', 'Luna'),   -- C0001
    ('71000002', 'Diego Salas',   '910000002', 'Dago'),   -- C0002
    ('71000003', 'Valeria Ríos',  '910000003', 'Vale'),   -- C0003
    ('71000004', 'Bruno Vega',    NULL,        'BrunoV'), -- C0004
    ('71000005', 'Camila Torres', '910000005', NULL),     -- C0005
    ('71000006', 'Andrés Paredes','910000006', 'Andro'),  -- C0006
    ('71000007', 'Sofía León',    NULL,        'Sofi'),   -- C0007
    ('71000008', 'Mateo Flores',  '910000008', NULL);     -- C0008

-- 4. MEMBRESÍAS
-- Lucía tiene 10 % de descuento durante noviembre.
-- Diego tiene 20 % desde el 15 hasta el 22 de noviembre, inclusive.

INSERT INTO Membresia
    (id_cliente, fecha_inicio, fecha_vencimiento, porcentaje_descuento)
VALUES
    ('C0001', '2026-11-01', '2026-11-30', 10.00),
    ('C0002', '2026-11-15', '2026-11-22', 20.00);

-- 5. ALQUILERES HISTÓRICOS
-- Duración en minutos. El importe pagado ya incluye el descuento vigente.

INSERT INTO Alquiler
    (id_cliente, id_maquina, fecha_hora_inicio, duracion, importe_pagado, estado_alquiler)
VALUES
    -- Martes 10 de noviembre: 2 alquileres
    ('C0003', 'M0001', '2026-11-10 10:00:00',  60,  4.00, 'Concluido'),
    ('C0002', 'M0004', '2026-11-10 16:30:00',  30,  3.00, 'Concluido'),

    -- Viernes 13 de noviembre: 5 alquileres
    ('C0001', 'M0002', '2026-11-13 10:00:00', 120,  7.20, 'Concluido'),
    ('C0004', 'M0001', '2026-11-13 12:30:00',  30,  2.00, 'Concluido'),
    ('C0005', 'M0004', '2026-11-13 15:00:00',  60,  6.00, 'Concluido'),
    ('C0006', 'M0003', '2026-11-13 16:00:00', 180, 12.00, 'Concluido'),
    ('C0007', 'M0005', '2026-11-13 18:00:00', 120, 12.00, 'Concluido'),

    -- Lunes 16 de noviembre: 1 alquiler
    ('C0002', 'M0004', '2026-11-16 17:00:00', 120,  9.60, 'Concluido'),

    -- Jueves 19 de noviembre: 4 alquileres
    ('C0008', 'M0002', '2026-11-19 11:00:00',  60,  4.00, 'Concluido'),
    ('C0003', 'M0001', '2026-11-19 14:00:00', 120,  8.00, 'Concluido'),
    ('C0001', 'M0005', '2026-11-19 16:30:00',  60,  5.40, 'Concluido'),
    ('C0006', 'M0004', '2026-11-19 18:00:00',  30,  3.00, 'Concluido'),

    -- Domingo 22 de noviembre: 3 alquileres
    ('C0002', 'M0003', '2026-11-22 10:00:00', 180,  9.60, 'Concluido'),
    ('C0005', 'M0005', '2026-11-22 14:00:00', 120, 12.00, 'Concluido'),
    ('C0007', 'M0001', '2026-11-22 17:00:00',  60,  4.00, 'Concluido'),

    -- Sábado 28 de noviembre: 8 alquileres
    ('C0004', 'M0001', '2026-11-28 09:00:00',  60,  4.00, 'Concluido'),
    ('C0001', 'M0004', '2026-11-28 10:00:00', 120, 10.80, 'Concluido'),
    ('C0008', 'M0002', '2026-11-28 10:30:00', 180, 12.00, 'Concluido'),
    ('C0006', 'M0005', '2026-11-28 12:00:00',  60,  6.00, 'Concluido'),
    ('C0003', 'M0003', '2026-11-28 14:00:00',  30,  2.00, 'Concluido'),
    ('C0005', 'M0001', '2026-11-28 15:00:00', 120,  8.00, 'Concluido'),
    ('C0002', 'M0004', '2026-11-28 17:00:00', 120, 12.00, 'Concluido'),
    ('C0007', 'M0002', '2026-11-28 18:30:00',  60,  4.00, 'Concluido');

COMMIT;

-- 6. VERIFICACIÓN DEL REPORTE DIARIO

SELECT
    DATE(fecha_hora_inicio) AS fecha,
    COUNT(*) AS cantidad_alquileres,
    SUM(duracion) AS minutos_contratados,
    SUM(importe_pagado) AS ingreso_total
FROM Alquiler
GROUP BY DATE(fecha_hora_inicio)
ORDER BY fecha;