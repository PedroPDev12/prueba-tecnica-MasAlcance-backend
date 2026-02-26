# PruebaTecnica - MasAlcance

Backend REST API desarrollado con **Spring Boot** que consume datos de [JSONPlaceholder](https://jsonplaceholder.typicode.com), registra cada petición en una base de datos **PostgreSQL** y expone un CRUD completo sobre esos registros.

---

## 1. Cómo ejecutar el backend

### Prerrequisitos

- Java 17+
- Maven 3.8+
- PostgreSQL corriendo en `localhost:5432`

### Pasos

```bash
# 1. Clonar el repositorio
git clone <url-del-repo>
cd PruebaTecnica-MasAlcance

# 2. Compilar y ejecutar con Maven Wrapper
./mvnw spring-boot:run          # Linux / macOS
mvnw.cmd spring-boot:run        # Windows
```

La aplicación arranca en **`http://localhost:8080`** por defecto.

---

## 2. Configuración PostgreSQL

### Crear la base de datos

```sql
CREATE DATABASE "DB_MasAlcance_Test";
```

### Configuración en `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/DB_MasAlcance_Test
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

> Ajusta `username` y `password` según tu instalación local de PostgreSQL.  
> Con `ddl-auto=update`, Hibernate crea o actualiza la tabla `request_logs` automáticamente al iniciar.

---

## 3. Arquitectura

```
Controller  →  Service  →  Repository  →  PostgreSQL
```

| Capa | Clase | Responsabilidad |
|------|-------|-----------------|
| **Controller** | `ExternalController` | Recibe peticiones HTTP hacia la API externa, delega en `JsonPlaceholderService` y guarda el log |
| **Controller** | `RequestLogController` | CRUD completo sobre los registros de peticiones |
| **Service** | `JsonPlaceholderService` | Consume la API de JSONPlaceholder usando `RestTemplate` |
| **Service** | `RequestLogService` | Lógica de negocio: serializa la respuesta a JSON y persiste el log |
| **Repository** | `RequestLogRepository` | Extiende `JpaRepository` para operaciones sobre la tabla `request_logs` |
| **Model** | `RequestLog` | Entidad JPA con campos `id`, `endpoint`, `method`, `response`, `createdAt` |

---

## 4. Endpoints disponibles

### API Externa (consume JSONPlaceholder)

| Método | URL | Descripción |
|--------|-----|-------------|
| `GET` | `/api/users` | Lista todos los usuarios |
| `GET` | `/api/users?error=true` | Fuerza un error 500 controlado |
| `GET` | `/api/posts` | Lista todos los posts |
| `GET` | `/api/albums/{userId}` | Lista los álbumes de un usuario específico |

### Logs de Peticiones (CRUD)

| Método | URL | Descripción |
|--------|-----|-------------|
| `GET` | `/api/logs` | Obtiene todos los registros de peticiones |
| `POST` | `/api/logs` | Crea un registro manualmente |
| `PUT` | `/api/logs/{id}` | Actualiza un registro existente |
| `DELETE` | `/api/logs/{id}` | Elimina un registro por ID |

#### Ejemplo body para `POST /api/logs`

```json
{
  "endpoint": "/users",
  "method": "GET",
  "response": "[{\"id\":1,\"name\":\"Leanne Graham\"}]"
}
```

---

## 5. Cómo simular un error

El endpoint `/api/users` acepta el parámetro `?error=true` para disparar una excepción controlada con HTTP **500**.

```bash
# Con curl
curl http://localhost:8080/api/users?error=true

# Respuesta esperada
HTTP/1.1 500
{
  "status": 500,
  "error": "Internal Server Error",
  "message": "Error simulado en usuarios"
}
```

Esto permite probar el manejo de errores en el frontend sin depender de fallos reales de la API externa.

---

## 6. Tecnologías usadas

| Tecnología | Versión | Uso |
|------------|---------|-----|
| **Java** | 17 | Lenguaje principal |
| **Spring Boot** | 4.0.3 | Framework base |
| **Spring Web MVC** | — | Controladores REST |
| **Spring Data JPA** | — | Acceso a datos |
| **Hibernate** | — | ORM, generación del esquema |
| **PostgreSQL** | — | Base de datos relacional |
| **RestTemplate** | — | Cliente HTTP para JSONPlaceholder |
| **Jackson** | — | Serialización / deserialización JSON |
| **Lombok** | — | Reducción de boilerplate |
| **Maven** | 3.8+ | Gestión de dependencias y build |
