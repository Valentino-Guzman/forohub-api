# ForoHub API
## Descripción

ForoHub API es una **API REST desarrollada con Spring Boot** que permite gestionar un foro donde los usuarios pueden crear, consultar, actualizar y eliminar tópicos relacionados con cursos o temas específicos.

El proyecto fue desarrollado como parte del **challenge ForoHub del programa Oracle Next Education (ONE)** y tiene como objetivo aplicar buenas prácticas en el desarrollo de **APIs seguras, escalables y estructuradas** utilizando tecnologías modernas del ecosistema Java.

La aplicación implementa autenticación basada en **JWT (JSON Web Token)** mediante **Spring Security**, lo que permite proteger los endpoints y controlar el acceso a los recursos.

Este proyecto sigue una **arquitectura por capas**, separando claramente las responsabilidades entre controladores, lógica de negocio y acceso a datos.

---

## Características

* Autenticación de usuarios con **JWT**
* API REST siguiendo buenas prácticas
* CRUD completo de tópicos
* Seguridad implementada con **Spring Security**
* Persistencia de datos con **Spring Data JPA**
* Migraciones de base de datos con **Flyway**
---

## Tecnologías utilizadas

* **Java 17**
* **Spring Boot**
* **Spring Security**
* **JWT (JSON Web Token)**
* **Spring Data JPA**
* **MySQL**
* **Flyway**
* **Lombok**
* **Maven**
---

## Estructura del proyecto

```
src
 └── main
     ├── java
     │   └── com.alura.forohub
     │        ├── controller
     │        ├── domain
     │        │    ├── curso
     │        │    ├── topico
     │        │    └── usuario
     │        ├── repository
     │        ├── security
     │        └── service
     └── resources
         ├── application.properties
         └── db/migration
```

---

## Instalación y ejecución

### 1. Clonar el repositorio

```
git clone https://github.com/Valentino-Guzman/forohub-api.git
```

### 2. Entrar al directorio del proyecto

```
cd forohub-api
```

### 3. Configurar la base de datos

Editar el archivo **application.properties** con las credenciales de tu base de datos.

```
spring.datasource.url=jdbc:mysql://localhost/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

### 4. Ejecutar la aplicación

```
mvn spring-boot:run
```

La aplicación se ejecutará en:

```
http://localhost:8080
```

---

## Autenticación

La API utiliza **Spring Security con autenticación JWT**.

Flujo de autenticación:

1. El usuario envía sus credenciales (correo y contraseña).
2. El servidor valida las credenciales.
3. Se genera un **token JWT**.
4. El cliente debe incluir el token en las peticiones posteriores.

Ejemplo de header para las peticiones protegidas:

```
Authorization: Bearer TU_TOKEN_JWT
```

---

## Endpoints principales

### Autenticación

```
POST /login
```

Ejemplo de body:

```json
{
  "correo": "usuario@email.com",
  "contrasena": "123456"
}
```

---

### Tópicos

Obtener todos los tópicos

```
GET /topicos
```

Obtener un tópico por ID

```
GET /topicos/{id}
```

Crear un nuevo tópico

```
POST /topicos
```

Actualizar un tópico

```
PUT /topicos/{id}
```

Eliminar un tópico

```
DELETE /topicos/{id}
```

---

## Documentación de la API

Swagger está disponible en:

```
http://localhost:8080/swagger-ui.html
```

Desde allí es posible visualizar y probar todos los endpoints de la API.

---

## Base de datos

La aplicación utiliza **MySQL** para el almacenamiento de datos y **Flyway** para gestionar las migraciones de la base de datos.

Las migraciones se encuentran en:

```
src/main/resources/db/migration
```

Esto permite mantener versionado el esquema de la base de datos y facilitar su evolución.

---

## Mejoras futuras

* Sistema de respuestas a los tópicos
* Implementación de roles y permisos (ADMIN / USER)
* Paginación y filtrado avanzado
* Sistema de búsqueda de tópicos
* Despliegue con **Docker**
* Integración con un frontend

---

## Autor

**Valentino Guzmán**

GitHub
https://github.com/Valentino-Guzman

Portfolio
https://valentino-guzman.github.io/portfolio/

---
