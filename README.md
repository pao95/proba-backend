# ProbaStatistics - Aplicación Spring Boot con PostgreSQL

Esta es una aplicación Spring Boot que utiliza PostgreSQL como base de datos, configurada con Docker para facilitar el desarrollo.

## 📚 Tecnologías Utilizadas

- **Spring Boot**: Framework de aplicación
- **Spring Data JPA**: Persistencia de datos
- **PostgreSQL**: Base de datos relacional
- **Docker**: Contenedorización
- **Lombok**: Reducción de código boilerplate
- **Bean Validation**: Validación de datos
- **Maven**: Gestión de dependencias

## 📋 Prerrequisitos

- Java 17 o superior
- Maven 3.6+
- Docker y Docker Compose
- Git

## 🛠️ Configuración del Proyecto

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd probaStatistics
```

### 2. Iniciar la base de datos PostgreSQL con Docker

```bash
docker-compose up -d
```

Esto iniciará PostgreSQL en el puerto 5432

### 3. Verificar que la base de datos esté funcionando

```bash
docker-compose ps
```

### 4. Compilar y ejecutar la aplicación

```bash
mvn clean install
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📊 Estructura de la Base de Datos

## 👥 Usuarios de Prueba

La aplicación incluye un sistema de inicialización automática que crea usuarios de prueba cuando se inicia por primera vez:

### Roles de Prueba

| Usuario              | Email                       | Contraseña | Roles |
| -------------------- | --------------------------- | ---------- | ----- |
| **Administrador**    | `admin@probastatistics.com` | `admin123` | ADMIN |
| **Usuario Estándar** | `user@probastatistics.com`  | `user123`  | USER  |

### Usuarios de Prueba

La aplicación también crea 10 usuarios adicionales con rol USER:

- Ana García (`ana.garcia@example.com`)
- Carlos López (`carlos.lopez@example.com`)
- María Rodríguez (`maria.rodriguez@example.com`)
- Pedro Martínez (`pedro.martinez@example.com`)
- Laura Sánchez (`laura.sanchez@example.com`)
- Roberto Torres (`roberto.torres@example.com`)
- Carmen Vega (`carmen.vega@example.com`)
- Diego Morales (`diego.morales@example.com`)
- Sofia Herrera (`sofia.herrera@example.com`)
- Javier Ruiz (`javier.ruiz@example.com`)

### Entidad User

La aplicación incluye una entidad `User` con los siguientes campos:

| Campo        | Tipo          | Descripción                   | Restricciones                      |
| ------------ | ------------- | ----------------------------- | ---------------------------------- |
| `id`         | Long          | Identificador único           | Auto-incrementable                 |
| `name`       | String        | Nombre del usuario            | 2-100 caracteres, obligatorio      |
| `email`      | String        | Email del usuario             | Formato válido, único, obligatorio |
| `password`   | String        | Contraseña del usuario        | Mínimo 6 caracteres, obligatorio   |
| `created_at` | LocalDateTime | Fecha de creación             | Auto-generado                      |
| `updated_at` | LocalDateTime | Fecha de última actualización | Auto-actualizado                   |
| `roles`      | Set<Role>     | Roles del usuario             | Relación muchos a muchos           |

### Entidad Role

La aplicación incluye una entidad `Role` con los siguientes campos:

| Campo         | Tipo          | Descripción                   | Restricciones                       |
| ------------- | ------------- | ----------------------------- | ----------------------------------- |
| `id`          | Long          | Identificador único           | Auto-incrementable                  |
| `name`        | String        | Nombre del rol                | 2-50 caracteres, único, obligatorio |
| `description` | String        | Descripción del rol           | Máximo 255 caracteres               |
| `created_at`  | LocalDateTime | Fecha de creación             | Auto-generado                       |
| `updated_at`  | LocalDateTime | Fecha de última actualización | Auto-actualizado                    |
| `users`       | Set<User>     | Usuarios con este rol         | Relación muchos a muchos            |

## 🔌 API REST

### Endpoints de Usuarios

| Método   | Endpoint                                  | Descripción                    |
| -------- | ----------------------------------------- | ------------------------------ |
| `GET`    | `/api/users`                              | Obtener todos los usuarios     |
| `GET`    | `/api/users/{id}`                         | Obtener usuario por ID         |
| `GET`    | `/api/users/email/{email}`                | Obtener usuario por email      |
| `POST`   | `/api/users`                              | Crear nuevo usuario            |
| `PUT`    | `/api/users/{id}`                         | Actualizar usuario existente   |
| `DELETE` | `/api/users/{id}`                         | Eliminar usuario               |
| `GET`    | `/api/users/search?name={name}`           | Buscar usuarios por nombre     |
| `GET`    | `/api/users/exists/{email}`               | Verificar si existe email      |
| `POST`   | `/api/users/{userId}/roles`               | Asignar roles a usuario        |
| `POST`   | `/api/users/{userId}/roles/{roleId}`      | Agregar rol a usuario          |
| `DELETE` | `/api/users/{userId}/roles/{roleId}`      | Remover rol de usuario         |
| `GET`    | `/api/users/by-role/{roleName}`           | Obtener usuarios por rol       |
| `GET`    | `/api/users/{userId}/has-role/{roleName}` | Verificar si usuario tiene rol |

### Endpoints de Roles

| Método   | Endpoint                                           | Descripción                  |
| -------- | -------------------------------------------------- | ---------------------------- |
| `GET`    | `/api/roles`                                       | Obtener todos los roles      |
| `GET`    | `/api/roles/{id}`                                  | Obtener rol por ID           |
| `GET`    | `/api/roles/name/{name}`                           | Obtener rol por nombre       |
| `POST`   | `/api/roles`                                       | Crear nuevo rol              |
| `PUT`    | `/api/roles/{id}`                                  | Actualizar rol existente     |
| `DELETE` | `/api/roles/{id}`                                  | Eliminar rol                 |
| `GET`    | `/api/roles/search/name?name={name}`               | Buscar roles por nombre      |
| `GET`    | `/api/roles/search/description?description={desc}` | Buscar roles por descripción |
| `GET`    | `/api/roles/exists/{name}`                         | Verificar si existe rol      |
| `POST`   | `/api/roles/init`                                  | Crear roles por defecto      |
