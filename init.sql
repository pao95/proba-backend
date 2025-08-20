-- Script de inicialización para la base de datos proba_statistics

-- Crear la base de datos si no existe
-- (PostgreSQL ya crea la base de datos desde las variables de entorno)

-- Crear extensiones útiles
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Comentario sobre la estructura
-- Las tablas se crearán automáticamente por JPA/Hibernate
