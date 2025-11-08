# Sistema de Gestión de Parqueadero

## Descripción
Aplicación web para la gestión de entradas y salidas de vehículos en un parqueadero, desarrollada con Spring Boot y Thymeleaf. El sistema implementa tres roles de usuario: Administrador, Acomodador y Cliente, cada uno con permisos específicos.

## Características Principales

### Roles de Usuario
- **Administrador**: Gestión completa de vehículos (CRUD), incluyendo registro de entradas/salidas y configuración del sistema.
- **Acomodador**: Visualización de vehículos y actualización de ubicaciones.
- **Cliente**: Solo visualización de información de vehículos.

### Funcionalidades
- Registro de vehículos con validación de datos
- Gestión de tipos de vehículos
- Control de acceso basado en roles
- Interfaz intuitiva y responsiva
- Documentación de API con Swagger

## Tecnologías Utilizadas
- **Backend**: 
  - Java 21
  - Spring Boot 3.5.7
  - Spring Security
  - Spring Data JPA
  - Hibernate
  - PostgreSQL
- **Frontend**:
  - Thymeleaf
  - Bootstrap 5.2.3
  - Font Awesome 6.0.0
  - JavaScript
- **Herramientas**:
  - Maven
  - Springdoc OpenAPI (Swagger UI)
  - Git/GitHub

## Requisitos del Sistema
- Java 21 o superior
- Maven 3.6.3 o superior
- PostgreSQL 14 o superior
- Navegador web moderno (Chrome, Firefox, Edge, etc.)

## Instalación

### 1. Clonar el repositorio
```bash
git clone [URL_DEL_REPOSITORIO]
cd spring_restful_swagger
```

### 2. Configuración de la base de datos
1. Crear una base de datos PostgreSQL llamada `REST`
2. Configurar las credenciales en `application.properties`

### 3. Configuración de la aplicación
Asegúrate de que el archivo `application.properties` contenga la configuración correcta:

```properties
# Configuración de la base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/REST
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.datasource.driver-class-name=org.postgresql.Driver

# Configuración de JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Configuración del servidor
server.port=8080
server.servlet.context-path=/

# Configuración de Spring Security
spring.security.user.name=admin
spring.security.user.password=admin123
spring.security.user.roles=ADMINISTRADOR

# Configuración de Swagger
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
```

### 4. Compilar y ejecutar la aplicación
```bash
mvn clean install
mvn spring-boot:run
```

## Acceso a la aplicación
- **URL de la aplicación**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs (JSON)**: http://localhost:8080/v3/api-docs

## Usuarios por defecto
- **Administrador**:
  - Usuario: admin
  - Contraseña: admin123
  - Rol: ADMINISTRADOR

- **Acomodador**:
  - Usuario: acomodador
  - Contraseña: acomodador123
  - Rol: ACOMODADOR

- **Cliente**:
  - Usuario: cliente
  - Contraseña: cliente123
  - Rol: CLIENTE

## Estructura del Proyecto
```
src/
├── main/
│   ├── java/
│   │   └── co/edu/usco/pw/spring_restful_swagger/
│   │       ├── config/           # Configuraciones de la aplicación
│   │       ├── controller/       # Controladores MVC y REST
│   │       ├── model/            # Entidades JPA
│   │       ├── repository/       # Repositorios de datos
│   │       ├── security/         # Configuración de seguridad
│   │       └── service/          # Lógica de negocio
│   └── resources/
│       ├── static/               # Archivos estáticos (CSS, JS, imágenes)
│       ├── templates/            # Plantillas Thymeleaf
│       └── application.properties # Configuración de la aplicación
└── test/                        # Pruebas unitarias y de integración
```

## Documentación de la API
La documentación de la API está disponible a través de Swagger UI en:
- http://localhost:8080/swagger-ui.html

