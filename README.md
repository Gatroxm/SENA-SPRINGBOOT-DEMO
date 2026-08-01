# SENA-SPRINGBOOT-DEMO

**API REST** de ejemplo construida con **Java 21**, **Spring Boot 3**, **Spring Data JPA (Hibernate)** y **SQL Server** como evidencia para el **SENA**.

Desarrollado por **GatroxM.dev**

---

## Descripción

Proyecto backend que expone una API REST completa con operaciones **CRUD** sobre la entidad `Proyecto`. No utiliza interfaces gráficas, Thymeleaf, JSP, Angular, React, Vue ni HTML: es **100% backend**.

La aplicación:
- Se conecta a **SQL Server** en `localhost:1433`.
- Crea la tabla `proyecto` automáticamente con **Hibernate** (`ddl-auto=update`).
- Inserta **datos de prueba** automáticamente mediante `data.sql`.
- Expone la API REST en `http://localhost:8080/api/proyectos`.
- Documenta la API con **Swagger OpenAPI** en `/swagger-ui/index.html`.
- Incluye **colección de Postman** lista para importar.

---

## Tecnologías

| Tecnología | Versión |
|-----------|---------|
| Java | 21 (compile compatible con JDK 17+) |
| Spring Boot | 3.4.5 |
| Spring Data JPA | (Hibernate 6) |
| Maven | 3.9.x |
| SQL Server | JDBC Driver |
| Springdoc OpenAPI | 2.7.0 |
| Lombok | gestionado por Spring Boot |
| Bean Validation | `@NotBlank`, `@Size` |

> Nota: el `pom.xml` declara `java.version=21`. Para compilar en esta máquina (JDK 17) el plugin de compilación usa `release=17`; el proyecto corre sin problemas en Java 21 o superior.

---

## Arquitectura

Arquitectura en capas, en el paquete base `com.gatroxm.senaspringboot`:

```
src/main/java/com/gatroxm/senaspringboot
 ├── controller   → ProyectoController   (expone los endpoints REST)
 ├── service      → ProyectoService      (lógica de negocio, sin lógica en el controller)
 ├── repository   → ProyectoRepository   (Spring Data JPA, JpaRepository)
 ├── entity       → Proyecto             (entidad JPA mapeada a la tabla proyecto)
 ├── dto          → ProyectoRequest / ProyectoResponse (DTOs de entrada y salida)
 ├── exception    → ResourceNotFoundException, ApiError, GlobalExceptionHandler
 ├── config       → OpenApiConfig        (configuración Swagger)
 └── SenaSpringBootApplication.java      (clase principal)

src/main/resources
 ├── application.properties   (configuración de la aplicación)
 └── data.sql                 (datos de prueba)
```

Flujo de una petición: **Controller → Service → Repository → SQL Server**.

---

## Base de datos

| Parámetro | Valor |
|-----------|-------|
| Motor | SQL Server |
| Servidor | localhost |
| Puerto | 1433 |
| Base de datos | SENA_SPRING |
| Usuario | sa |
| Password | 123456 |

La tabla se crea automáticamente:

```sql
CREATE TABLE proyecto (
    id          BIGINT IDENTITY PRIMARY KEY,
    nombre      VARCHAR(100)  NOT NULL,
    descripcion VARCHAR(300),
    tecnologia  VARCHAR(100)  NOT NULL,
    estado      VARCHAR(50)   NOT NULL
);
```

> Si la base de datos `SENA_SPRING` no existe, créala antes con:
> ```sql
> CREATE DATABASE SENA_SPRING;
> ```

---

## Endpoints

| Método | Endpoint | Descripción | Códigos |
|--------|----------|-------------|---------|
| GET | `/api/proyectos` | Lista todos los proyectos | 200 |
| GET | `/api/proyectos/{id}` | Consulta un proyecto por id | 200, 404 |
| POST | `/api/proyectos` | Crea un nuevo proyecto | 201, 400 |
| PUT | `/api/proyectos/{id}` | Actualiza un proyecto existente | 200, 400, 404 |
| DELETE | `/api/proyectos/{id}` | Elimina un proyecto por id | 204, 404 |

Ejemplo de cuerpo JSON para **POST / PUT**:

```json
{
  "nombre": "App de Pedidos",
  "descripcion": "Aplicación para la gestión de pedidos y domicilios.",
  "tecnologia": "Java, Spring Boot, SQL Server",
  "estado": "EN DESARROLLO"
}
```

Validaciones: `nombre`, `tecnologia` y `estado` son obligatorios (`@NotBlank`) y `descripcion` es opcional con límite de 300 caracteres (`@Size`).

---

## Cómo ejecutar

### Requisitos previos

1. **JDK 17 o superior** instalado.
2. **Maven 3.9+** instalado.
3. **SQL Server** corriendo en `localhost:1433` con las credenciales `sa / 123456`.
4. Base de datos `SENA_SPRING` creada.

### Comandos Maven

Compilar y empaquetar (sin errores):

```bash
mvn clean install
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

Generar el JAR ejecutable y lanzarlo:

```bash
mvn clean package
java -jar target/sena-springboot-demo-1.0.0.jar
```

Al iniciar verás en consola los inserts y la tabla creada automáticamente.

---

## Cómo probar con Postman

1. Abre Postman → **Import** → selecciona `postman/sena-springboot-demo.postman_collection.json`.
2. Define la variable de colección `baseUrl = http://localhost:8080`.
3. Ejecuta las peticiones en orden:

   1. **GET - Listar proyectos**: verás los 5 proyectos de prueba.
   2. **GET - Consultar proyecto por id**: prueba con `{{proyectoId}} = 1`.
   3. **POST - Crear proyecto**: crea uno nuevo (responde 201).
   4. **PUT - Actualizar proyecto**: actualiza el id indicado (responde 200).
   5. **DELETE - Eliminar proyecto**: elimina el id indicado (responde 204).

### Swagger

Abre en el navegador:

```
http://localhost:8080/swagger-ui/index.html
```

Desde Swagger también puedes ejecutar cada endpoint sin Postman.

---

## Capturas sugeridas (para la evidencia)

- **SQL Server Management Studio**: tabla `proyecto` creada con los 5 registros de prueba.
- **Consola**: salida de `mvn clean install` con `BUILD SUCCESS`.
- **Consola**: salida de `mvn spring-boot:run` con `Started SenaSpringBootApplication`.
- **Postman**: respuesta JSON de `GET /api/proyectos`.
- **Postman**: respuesta 404 de `GET /api/proyectos/999`.
- **Postman**: respuesta 201 de `POST /api/proyectos`.
- **Postman**: respuesta 400 al enviar `nombre` vacío.
- **Swagger**: interfaz `/swagger-ui/index.html` mostrando los endpoints.

---

## Estructura del repositorio

```
SENA-SPRINGBOOT-DEMO/
 ├── pom.xml
 ├── README.md
 ├── .gitignore
 ├── postman/
 │    └── sena-springboot-demo.postman_collection.json
 └── src/main/
      ├── java/com/gatroxm/senaspringboot/
      │    ├── controller/
      │    ├── service/
      │    ├── repository/
      │    ├── entity/
      │    ├── dto/
      │    ├── exception/
      │    ├── config/
      │    └── SenaSpringBootApplication.java
      └── resources/
           ├── application.properties
           └── data.sql
```

---

## Licencia

Proyecto educativo de demostración. **© GatroxM.dev**
