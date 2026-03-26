# TaskFlow API

> API RESTful para gestión de tareas desarrollada con Spring Boot

## 🚀 Tecnologías

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database
- Swagger/OpenAPI
- Thymeleaf
- Maven

## 📋 Funcionalidades

- ✅ CRUD completo de tareas
- ✅ Filtrado por estado (PENDING, IN_PROGRESS, COMPLETED)
- ✅ Actualización parcial de estados (PATCH)
- ✅ Validaciones de datos
- ✅ Documentación automática con Swagger
- ✅ Interfaz web informativa

## 📡 Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/tasks` | Listar todas las tareas |
| GET | `/api/tasks/{id}` | Obtener tarea por ID |
| GET | `/api/tasks/status/{status}` | Filtrar tareas por estado |
| POST | `/api/tasks` | Crear nueva tarea |
| PUT | `/api/tasks/{id}` | Actualizar tarea completa |
| PATCH | `/api/tasks/{id}/status` | Actualizar solo el estado |
| DELETE | `/api/tasks/{id}` | Eliminar tarea |

## 🛠️ Ejecutar localmente

```bash
git clone https://github.com/TU_USUARIO/taskflow-api.git
cd taskflow-api
./mvnw spring-boot:run