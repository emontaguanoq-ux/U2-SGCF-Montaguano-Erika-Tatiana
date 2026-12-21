# Sistema de Gestión de Cotizaciones (SGCF)

## 1. Descripción del proyecto

El Sistema de Gestión de Cotizaciones (SGCF) es una aplicación desarrollada con Spring Boot que permite registrar, consultar, actualizar y eliminar cotizaciones mediante una API REST. También cuenta con una vista administrativa para visualizar las cotizaciones registradas.

## 2. Requisitos del sistema

Para ejecutar el proyecto se necesita:

- Java JDK 21.
- Apache Maven.
- IntelliJ IDEA o cualquier entorno de desarrollo compatible con Java.
- Postman para realizar las pruebas de la API REST.
- Navegador web.

## 3. Tecnologías utilizadas

- Java 21.
- Spring Boot 4.2.1.
- Spring Web para la creación de servicios REST.
- Thymeleaf para la vista administrativa.
- Maven para la gestión del proyecto.

## 4. Instalación del proyecto

1. Descargar o clonar el repositorio de GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Verificar que esté configurado el JDK 21.
4. Esperar a que Maven descargue las dependencias necesarias.

## 5. Ejecución del proyecto

Ejecutar la clase principal `SgcfCotizacionesApplication`.

La aplicación se ejecuta en:

`http://localhost:8090`

## 6. Endpoints de la API REST

| Método | Dirección | Operación |
|---|---|---|
| POST | /api/cotizaciones | Registrar cotización |
| GET | /api/cotizaciones | Listar cotizaciones |
| GET | /api/cotizaciones/{id} | Buscar cotización |
| PUT | /api/cotizaciones/{id} | Actualizar cotización |
| DELETE | /api/cotizaciones/{id} | Eliminar cotización |

## 7. Vista administrativa

Para visualizar el listado de cotizaciones ingresar a:

`http://localhost:8090/vista/cotizaciones`

## 8. Pruebas con Postman

Las pruebas de la API REST se realizan utilizando Postman. Se verifican las operaciones de registro, consulta, actualización y eliminación, así como las respuestas ante datos inválidos, registros duplicados y cotizaciones inexistentes.

## 9. Consideraciones

Los registros de cotizaciones se almacenan temporalmente en memoria. Por esta razón, al reiniciar la aplicación, los datos registrados se pierden.
