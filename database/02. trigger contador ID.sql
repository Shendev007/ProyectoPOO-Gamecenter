-- Trigger contador ID

USE gamecenter;

-- 1. TABLA DE CONTADORES

CREATE TABLE ContadorId (
    tabla VARCHAR(30) NOT NULL,
    ultimo_numero INT UNSIGNED NOT NULL DEFAULT 0,

    PRIMARY KEY (tabla)
);

INSERT INTO ContadorId (tabla, ultimo_numero)
VALUES
    ('Usuario', 0),
    ('Cliente', 0),
    ('Membresia', 0),
    ('TipoMaquina', 0),
    ('Maquina', 0),
    ('Alquiler', 0);

-- 2. GENERACIÓN DE CÓDIGOS

DELIMITER $$

-- Usuario: U0001
CREATE TRIGGER trg_usuario_id
BEFORE INSERT ON Usuario
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'Usuario';

    SET NEW.id_usuario = (
        SELECT CONCAT('U', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'Usuario'
    );
END$$

-- Cliente: C0001
CREATE TRIGGER trg_cliente_id
BEFORE INSERT ON Cliente
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'Cliente';

    SET NEW.id_cliente = (
        SELECT CONCAT('C', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'Cliente'
    );
END$$

-- Membresía: MB0001
CREATE TRIGGER trg_membresia_id
BEFORE INSERT ON Membresia
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'Membresia';

    SET NEW.id_membresia = (
        SELECT CONCAT('MB', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'Membresia'
    );
END$$

-- Tipo de máquina: T0001
CREATE TRIGGER trg_tipomaquina_id
BEFORE INSERT ON TipoMaquina
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'TipoMaquina';

    SET NEW.id_tipo = (
        SELECT CONCAT('T', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'TipoMaquina'
    );
END$$

-- Máquina: M0001
CREATE TRIGGER trg_maquina_id
BEFORE INSERT ON Maquina
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'Maquina';

    SET NEW.id_maquina = (
        SELECT CONCAT('M', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'Maquina'
    );
END$$

-- Alquiler: A0001
CREATE TRIGGER trg_alquiler_id
BEFORE INSERT ON Alquiler
FOR EACH ROW
BEGIN
    UPDATE ContadorId
    SET ultimo_numero = ultimo_numero + 1
    WHERE tabla = 'Alquiler';

    SET NEW.id_alquiler = (
        SELECT CONCAT('A', LPAD(ultimo_numero, GREATEST(4, CHAR_LENGTH(ultimo_numero)), '0'))
        FROM ContadorId
        WHERE tabla = 'Alquiler'
    );
END$$

DELIMITER ;

-- 3. VERIFICACIÓN

SHOW TRIGGERS FROM gamecenter;

SELECT tabla, ultimo_numero
FROM ContadorId
ORDER BY tabla;