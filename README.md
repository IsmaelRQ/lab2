# Laboratorio 2 - Ingeniería de Software II

**Tecnológico de Antioquia – Institución Universitaria**

Aplicación web Java EE con arquitectura multicapa: JSF, EJB, JPA y Ajax.

## Ejercicios

### Ejercicio 1: Consulta Bancaria con Ajax
Consulta de saldo bancario usando `execute="@form"` y `render` con Ajax en JSF.

### Ejercicio 2: Búsqueda Dinámica con CriteriaBuilder
Tabla que se actualiza automáticamente mientras el usuario escribe, usando Ajax `keyup` y `CriteriaBuilder`.

## Tecnologías
- Java EE 7
- JSF 2.2
- EJB 3.1
- JPA 2.1
- GlassFish 4.x
- MySQL

## Configuración
1. Ejecutar `sql/create_tables.sql` en MySQL
2. Crear un Connection Pool y JDBC Resource `jdbc/bancoajax` en GlassFish apuntando a la BD `bancoajax`
3. Abrir el proyecto en NetBeans y ejecutar con GlassFish
