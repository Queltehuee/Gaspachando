-- ============================================================
--  Script de base de datos - Proyecto Gaspachando
--  Motor: MySQL 8.x / MariaDB 10.x
--  Ejecutar completo (MySQL Workbench, consola o phpMyAdmin)
--  antes de iniciar la aplicacion.
-- ============================================================

DROP DATABASE IF EXISTS gaspachando;
CREATE DATABASE gaspachando
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gaspachando;

-- ------------------------------------------------------------
--  Tabla DESTINATARIO  (clase model.Destinatario)
-- ------------------------------------------------------------
CREATE TABLE destinatario (
    rut             VARCHAR(10)  NOT NULL,
    nombre          VARCHAR(50)  NOT NULL,
    ap_paterno      VARCHAR(50)  NOT NULL,
    ap_materno      VARCHAR(50)  NOT NULL,
    direccion       VARCHAR(100) NOT NULL,
    telefono        CHAR(9)      NOT NULL,
    numero_paquetes INT          NOT NULL DEFAULT 0,
    CONSTRAINT pk_destinatario PRIMARY KEY (rut),
    CONSTRAINT ck_destinatario_paquetes CHECK (numero_paquetes BETWEEN 0 AND 6)
) ENGINE = InnoDB;

-- ------------------------------------------------------------
--  Tabla PAQUETE  (clase model.Paquete y sus hijas:
--  PaqueteEstandar, PaqueteFragil, PaqueteQuimico)
--  El tipo de paquete se guarda en tipo_empaquetado.
--  El costo total NO se guarda: se calcula en el modelo.
-- ------------------------------------------------------------
CREATE TABLE paquete (
    codigo           CHAR(6)      NOT NULL,
    peso             DOUBLE       NOT NULL,
    cant_elementos   INT          NOT NULL,
    tamano_paquete   VARCHAR(10)  NOT NULL,
    tipo_empaquetado VARCHAR(10)  NOT NULL,
    fecha_ingreso    DATE         NOT NULL,
    fecha_salida     DATE         NULL,
    fecha_reingreso  DATE         NULL,
    estado           VARCHAR(20)  NOT NULL DEFAULT 'Almacenado',
    ubicacion        VARCHAR(100) NOT NULL,
    rut_destinatario VARCHAR(10)  NOT NULL,
    CONSTRAINT pk_paquete PRIMARY KEY (codigo),
    CONSTRAINT fk_paquete_destinatario FOREIGN KEY (rut_destinatario)
        REFERENCES destinatario (rut)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT ck_paquete_peso     CHECK (peso BETWEEN 1 AND 100),
    CONSTRAINT ck_paquete_elem     CHECK (cant_elementos > 0),
    CONSTRAINT ck_paquete_tamano   CHECK (tamano_paquete IN ('Chico', 'Mediano', 'Grande')),
    CONSTRAINT ck_paquete_tipo     CHECK (tipo_empaquetado IN ('Estandar', 'Fragil', 'Quimico')),
    CONSTRAINT ck_paquete_estado   CHECK (estado IN ('Almacenado', 'En despacho', 'Entregado'))
) ENGINE = InnoDB;

CREATE INDEX idx_paquete_destinatario ON paquete (rut_destinatario);
CREATE INDEX idx_paquete_estado       ON paquete (estado);
