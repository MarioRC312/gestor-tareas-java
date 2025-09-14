Gestor de Tareas - CRUD con Spring Boot

Este es mi primer proyecto en Java con Spring Boot.
Se trata de una API REST sencilla que permite gestionar tareas mediante operaciones CRUD:

- Crear una tarea

- Listar todas las tareas

- Actualizar una tarea

- Eliminar una tarea

El proyecto sigue una arquitectura básica en capas (controller, service, repository, model) y utiliza una base de datos en memoria (H2), por lo que no requiere configuraciones externas para funcionar.

Tecnologías utilizadas:

-Java 17+

-Spring Boot

-Spring Data JPA

-H2 Database

-Lombok

-Postman (para pruebas)


Estructura del proyecto:

src/main/java/com/proyectomarioruiz/gestor_tareas
 ┣ controller     # Controladores REST (endpoints)
 ┣ model          # Clases que representan datos (entidades)
 ┣ repository     # Interfaces para la base de datos
 ┣ service        # Lógica de negocio
 ┗ GestorTareasApplication.java  # Clase principal


Cómo ejecutar el proyecto

Clona el repositorio:

git clone https://github.com/MarioRC312/gestor-tareas-java.git
cd gestor-tareas-java

Ejecuta el proyecto con Maven o desde IntelliJ:

./mvnw spring-boot:run

La API estará disponible en:

http://localhost:8080/api/tareas


Próximos pasos / Mejoras

Conectar la API a una base de datos real (MySQL, PostgreSQL, etc.)

Añadir validaciones y manejo de errores personalizados

Implementar autenticación y autorización


Autor: Mario Ruiz
Proyecto de aprendizaje en Java + Spring Boot
