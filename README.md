# ForoHub - Challenge Foro Alura 🚀

![Portada del Proyecto](img/Imagen_Portada.jpg)

## 📝 Descripción
ForoHub es una API REST desarrollada en Java con Spring Boot para la gestión de un foro de discusiones. Implementa un CRUD completo de tópicos, persistencia en base de datos relacional, validaciones de reglas de negocio y un robusto sistema de seguridad.

## 🛠️ Tecnologías Utilizadas
- **Java 17** & **Spring Boot 3**
- **Spring Security** & **JWT** (JSON Web Token)
- **Spring Data JPA** & **MySQL**
- **Flyway** (Migraciones de base de datos)
- **Swagger UI** (SpringDoc OpenAPI)
- **Lombok** & **Maven**

## 🔐 Seguridad y Configuración
El proyecto utiliza **Variables de Entorno** para proteger datos sensibles. Antes de ejecutar, asegúrate de configurar las siguientes variables en tu IDE o sistema:

- `DB_USER`: Tu usuario de MySQL.
- `DB_PASSWORD`: Tu contraseña de MySQL.
- `JWT_SECRET`: Una clave secreta para la generación de tokens.

### Archivo application.properties

- `spring.datasource.username=${DB_USER}`
- `spring.datasource.password=${DB_PASSWORD}`
- `api.security.token.secret=${JWT_SECRET}`

## 🚀 Instalación y Ejecución
- Clona este repositorio.

- Crea una base de datos en MySQL llamada forohub_db.

- Configura las variables de entorno mencionadas arriba.

- Ejecuta el proyecto. Flyway creará las tablas automáticamente.

- Accede a la documentación interactiva en:
http://localhost:8080/swagger-ui.html

## 📌 Endpoints Principales
- POST /login: Autenticación y obtención de token.

- GET /topicos: Listado paginado de tópicos activos (permite filtrar por curso y año).

- POST /topicos: Registro de un nuevo tópico (Requiere Token).

- GET /topicos/{id}: Detalle de un tópico.

- PUT /topicos/{id}: Actualización de datos.

- DELETE /topicos/{id}: Eliminación lógica del sistema.

- GET /topicos/todos: Listado completo para auditoría (incluye eliminados).

## 👤 Autor
Desarrollado por `Pablo Kloster` - 2026.