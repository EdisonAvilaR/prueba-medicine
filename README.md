# API de Login

Servicio backend desarrollado con **Spring Boot** y **Java** para autenticación y control de registros.

**Requisito de despliegue:** Despliegar primero esta **API de Login** antes de iniciar la **API de Solicitudes** y el frontend.

## Requisitos previos

- **API de Login desplegada primero**
- Java 21 o superior
- Maven
- Base de datos configurada en `src/main/resources/application.properties`

## Configuración

1. Verifica que el servicio esté configurado en el puerto `8080` (`http://localhost:8080`).
2.Datos de conexion a base de datos src/main/resources/application.properties`.

## Endpoints

| `POST` | /auth/login | Inicia sesión y autentica al usuario
| `POST` | /auth/register | Registra un nuevo usuario

## Esquema BD

![Esquema de base de datos](https://github.com/user-attachments/assets/1bc41642-bb16-4b78-b47e-2d42ac42cb55)

## Ejecución

```bash
./mvnw spring-boot:run
