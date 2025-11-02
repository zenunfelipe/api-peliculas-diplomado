# API REST de Películas - Spring Boot

## 📋 Descripción
API REST completa para la gestión de películas (CRUD) desarrollada con Spring Boot, JPA/Hibernate y PostgreSQL.

## 🛠️ Tecnologías
- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **PostgreSQL 15**
- **Lombok**
- **Maven**
- **Docker & Docker Compose**

## 📦 Modelo de Datos

### Entidad: Peliculas
```java
{
  "id": Long,              // Generado automáticamente
  "titulo": String,        // Obligatorio
  "anno": String,
  "director": String,
  "calificacion": String,
  "sinopsis": String,      // Hasta 1000 caracteres
  "genero": String
}
```

## 🚀 Configuración

### 1. Base de Datos con Docker
```bash
docker-compose up -d
```

Esto levantará PostgreSQL con la siguiente configuración:
- **Puerto**: 5432
- **Base de datos**: db_peliculas
- **Usuario**: admin
- **Contraseña**: reto4

### 2. Ejecutar la Aplicación
```bash
./mvnw spring-boot:run
```

La API estará disponible en: `http://localhost:6785`

## 📡 Endpoints de la API

### Health Check
```
GET /api/v1/peliculas/health
```

### CRUD Básico (5 Endpoints)

#### 1. Crear nueva película
```
POST /api/v1/peliculas
Content-Type: application/json

{
  "titulo": "Inception",
  "anno": "2010",
  "director": "Christopher Nolan",
  "calificacion": "8.8",
  "sinopsis": "Un ladrón que roba secretos corporativos...",
  "genero": "Ciencia Ficción"
}
```

**Respuesta exitosa (201 Created):**
```json
{
  "success": true,
    "id": 1,
    "titulo": "Inception",
    "anno": "2010",
    "director": "Christopher Nolan",
    "calificacion": "8.8",
    "sinopsis": "Un ladrón que roba secretos corporativos...",
    "genero": "Ciencia Ficción"
  },
  },
  },
  "timestamp": "2025-11-02T10:00:00"
}
```

#### 2. Obtener todas las películas
```
GET /api/v1/peliculas
```

**Respuesta exitosa (200 OK):**
```json
{
  "success": true,
    {
      "id": 1,
      "titulo": "Inception",
      "anno": "2010",
      "director": "Christopher Nolan",
      "calificacion": "8.8",
      "sinopsis": "Un ladrón que roba secretos corporativos...",
      "genero": "Ciencia Ficción"
    }
  ],
  ],
  ],
  "timestamp": "2025-11-02T10:00:00"
}
```

#### 3. Obtener película por ID
```
GET /api/v1/peliculas/{id}
```

**Ejemplo:**
```
GET /api/v1/peliculas/1
```

#### 4. Actualizar película
```
PUT /api/v1/peliculas/{id}
Content-Type: application/json

{
  "titulo": "Inception",
  "anno": "2010",
  "director": "Christopher Nolan",
  "calificacion": "9.0",
  "sinopsis": "Un ladrón que roba secretos corporativos a través de los sueños...",
  "genero": "Ciencia Ficción"
}
```

#### 5. Eliminar película
```
DELETE /api/v1/peliculas/{id}
```

**Ejemplo:**
```
DELETE /api/v1/peliculas/1
```

## 🧪 Ejemplos con cURL

### Crear una película
```bash
curl -X POST http://localhost:6785/api/v1/peliculas \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Matrix",
    "anno": "1999",
    "director": "Wachowski",
    "calificacion": "8.7",
    "sinopsis": "Un hacker descubre la verdad sobre la realidad",
    "genero": "Ciencia Ficción"
  }'
```

### Obtener todas las películas
```bash
curl http://localhost:6785/api/v1/peliculas
```

### Obtener película por ID
```bash
curl http://localhost:6785/api/v1/peliculas/1
```

### Actualizar película
```bash
curl -X PUT http://localhost:6785/api/v1/peliculas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Matrix Reloaded",
    "anno": "2003",
    "director": "Wachowski",
    "calificacion": "7.2",
    "sinopsis": "La continuación de Matrix",
    "genero": "Ciencia Ficción"
  }'
```

### Eliminar película
```bash
curl -X DELETE http://localhost:6785/api/v1/peliculas/1
```


## 🔧 Configuración de la Base de Datos

El archivo `application.properties` contiene:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/db_peliculas
spring.datasource.username=admin
spring.datasource.password=reto4
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=6785
```

## ⚠️ Manejo de Errores

La API maneja automáticamente los errores con respuestas estructuradas:

### Recurso no encontrado (404)
```json
{
  "success": false,
  "timestamp": "2025-11-02T10:00:00"
  "data": null,
  "timestamp": "2025-10-31T10:00:00"

### Error del servidor (500)
```json
{
  "success": false,
  "success": false,
  "success": false,

  "data": null,
  "timestamp": "2025-10-31T10:00:00"


