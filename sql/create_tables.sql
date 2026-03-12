-- =============================================
-- Laboratorio 2 - Ingeniería de Software II
-- Script de creación de tablas y datos de prueba
-- =============================================

-- Base de datos para Ejercicio 1: Consulta Bancaria
CREATE DATABASE IF NOT EXISTS bancoajax;
USE bancoajax;

CREATE TABLE CUSTOMER (
    ID VARCHAR(20) PRIMARY KEY,
    FIRSTNAME VARCHAR(50),
    LASTNAME VARCHAR(50),
    BALANCE DOUBLE
);

INSERT INTO CUSTOMER VALUES ('C001', 'Juan', 'Perez', 1500000);
INSERT INTO CUSTOMER VALUES ('C002', 'Ana', 'Gomez', 3200000);
INSERT INTO CUSTOMER VALUES ('C003', 'Carlos', 'Lopez', 750000);
INSERT INTO CUSTOMER VALUES ('C004', 'Maria', 'Rodriguez', 5000000);

-- Tabla para Ejercicio 2: Búsqueda dinámica de Manufacturer
CREATE TABLE MANUFACTURER (
    MANUFACTURER_ID INTEGER PRIMARY KEY AUTO_INCREMENT,
    NAME VARCHAR(100),
    ADDRESSLINE1 VARCHAR(100),
    ADDRESSLINE2 VARCHAR(100),
    CITY VARCHAR(50),
    STATE VARCHAR(50),
    ZIP VARCHAR(20),
    PHONE VARCHAR(30),
    FAX VARCHAR(30),
    EMAIL VARCHAR(100),
    REP VARCHAR(50)
);

INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Acme Electronics', 'New York', 'NY', 'info@acme.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Advanced Tech Corp', 'Los Angeles', 'CA', 'contact@advtech.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Beta Manufacturing', 'Chicago', 'IL', 'sales@betamfg.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Creative Solutions', 'Houston', 'TX', 'info@creative.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Digital Systems Inc', 'Phoenix', 'AZ', 'support@digitalsys.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Apex Industries', 'Miami', 'FL', 'hello@apex.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Global Parts Ltd', 'Seattle', 'WA', 'info@globalparts.com');
INSERT INTO MANUFACTURER (NAME, CITY, STATE, EMAIL) VALUES ('Avante Solutions', 'Denver', 'CO', 'contact@avante.com');
