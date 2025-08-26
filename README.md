# Codelab: Spring Boot con PostgreSQL

## Descripción del Proyecto

Este proyecto es una aplicación REST API desarrollada con **Spring Boot** que permite gestionar usuarios utilizando **PostgreSQL** como base de datos. La aplicación implementa operaciones básicas de creación y consulta de usuarios a través de endpoints HTTP.

## Arquitectura del Proyecto

La aplicación sigue el patrón de arquitectura en capas:

```
src/main/java/com/codelab/postgres/
├── PostgresApplication.java      # Clase principal de la aplicación
├── controller/
│   └── UserController.java       # Controlador REST para usuarios
├── dto/
│   └── UserDTO.java              # Data Transfer Object
├── entity/
│   └── User.java                 # Entidad JPA
├── exception/
│   └── UserNotFoundException.java # Excepción personalizada
└── repository/
    └── UserRepository.java       # Repositorio JPA
```

## Componentes Principales

### 1. Entidad User (`User.java`)
- **Tabla**: `users`
- **Campos**:
  - `id` (Long): Clave primaria autoincremental
  - `name` (String): Nombre del usuario
  - `email` (String): Correo electrónico del usuario

### 2. DTO - UserDTO (`UserDTO.java`)
- Objeto de transferencia de datos que encapsula la información del usuario
- Contiene únicamente `name` y `email` (sin el `id`)

### 3. Controlador REST (`UserController.java`)
- **Base URL**: `/v1/user`
- **Endpoints disponibles**:
  - `POST /v1/user`: Crear nuevo usuario
  - `GET /v1/user/{id}`: Obtener usuario por ID

### 4. Repositorio (`UserRepository.java`)
- Extiende `JpaRepository<User, Long>`
- Proporciona operaciones CRUD automáticas

## Configuración de Base de Datos

La aplicación se conecta a PostgreSQL con la siguiente configuración (`application.properties`):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/<name_db>
spring.datasource.username=<user>
spring.datasource.password=<password>
spring.jpa.hibernate.ddl-auto=update
```

## Dependencias Principales

- **Spring Boot Starter Web**: Para crear la API REST
- **Spring Boot Starter Data JPA**: Para el manejo de base de datos
- **PostgreSQL Driver**: Para la conexión con PostgreSQL
- **Java 21**: Versión de Java utilizada

## Uso de la Aplicación

### 1. Crear un Usuario (POST)

**Endpoint**: `POST http://localhost:8080/v1/user`

**Cuerpo de la petición (JSON)**:
```json
{
    "name": "Juan Pérez",
    "email": "juan.perez@example.com"
}
```

**Respuesta**:
```json
{
    "id": 1,
    "name": "Juan Pérez",
    "email": "juan.perez@example.com"
}
```

![Creación de usuario en Postman](imgs/img.png)

*La imagen muestra la petición POST en Postman para crear un nuevo usuario, incluyendo el JSON de respuesta con el ID generado automáticamente.*

### 2. Consultar Usuario por ID (GET)

**Endpoint**: `GET http://localhost:8080/v1/user/{id}`

**Ejemplo**: `GET http://localhost:8080/v1/user/2
`
![Verificación en Postman](imgs/img_2.png)

la imagen muestra la petición GET en Postman para consultar un usuario por su ID, incluyendo el JSON de respuesta con los datos del usuario.
### 3. Verificación en Base de Datos

![Verificación en PostgreSQL](imgs/img_1.png)

*La imagen muestra la consulta directa a la base de datos PostgreSQL confirmando que el usuario se ha guardado correctamente en la tabla `users`.*

## Funcionalidades Implementadas

✅ **Crear Usuario**: Permite registrar nuevos usuarios con nombre y email  
✅ **Consultar Usuario**: Busca usuarios por su ID único  
✅ **Validación**: Manejo de excepciones cuando no se encuentra un usuario  
✅ **Persistencia**: Almacenamiento en base de datos PostgreSQL  
✅ **Auto-incremento**: Generación automática de IDs  

## Requisitos para Ejecutar

1. **Java 21** instalado
2. **PostgreSQL** corriendo en localhost:5432
3. **Base de datos** `codelab` creada
4. **Usuario PostgreSQL**: `postgres` con contraseña `admin`

## Comandos para Ejecutar

```bash
# Compilar el proyecto
./mvnw clean compile

# Ejecutar la aplicación
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Flujo de Trabajo Demostrado

1. **Paso 1**: Se realiza una petición POST desde Postman con los datos del usuario
2. **Paso 2**: La aplicación procesa la petición, crea la entidad User y la guarda en PostgreSQL
3. **Paso 3**: Se retorna la respuesta JSON con el usuario creado (incluyendo el ID generado)
4. **Paso 4**: Se verifica directamente en la base de datos que el registro se almacenó correctamente

Este proyecto demuestra la integración exitosa entre Spring Boot y PostgreSQL para crear una API REST funcional.
