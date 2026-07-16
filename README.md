<div align="center">

# Actividad Spring Boot - Endpoints REST

---

![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

---

**Instituto Tecnologico Nacional de Mexico - Instituto Tecnologico de Oaxaca**

| | |
|---|---|
| **Carrera** | Ingenieria en Sistemas Computacionales |
| **Materia** | Programacion Web |
| **Actividad** | Controladores y Endpoints con Spring Boot |
| **Alumno** | Sanchez Chavez Edwin Noe |

[![GitHub Edwin](https://img.shields.io/badge/GitHub-Edwin-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/noeEdwin)
[![Repositorio](https://img.shields.io/badge/GitHub-Repositorio-222222?style=for-the-badge&logo=github&logoColor=white)](https://github.com/noeEdwin/SCENact1_t4)

</div>

---

## Descripcion

Este proyecto es una aplicacion sencilla con **Spring Boot** que expone varios endpoints HTTP para responder texto y datos en formato JSON.

Se implementaron controladores propios para cumplir con la actividad:

1. Un endpoint para identificar el proyecto.
2. Un endpoint para regresar una lista simulada.
3. Un endpoint para regresar un objeto simple.
4. Un endpoint adicional con calificaciones.

## Endpoints disponibles

### En el VPS

- Nombre del proyecto:
  [http://142.93.14.114:8082/api/proyecto/nombre](http://142.93.14.114:8082/api/proyecto/nombre)
- Lista de materias:
  [http://142.93.14.114:8082/api/prograWeb/materias](http://142.93.14.114:8082/api/prograWeb/materias)
- Estado del alumno:
  [http://142.93.14.114:8082/api/prograWeb/estado](http://142.93.14.114:8082/api/prograWeb/estado)
- Calificaciones:
  [http://142.93.14.114:8082/api/prograWeb/calificaciones](http://142.93.14.114:8082/api/prograWeb/calificaciones)
- Vista Thymeleaf:
  [http://142.93.14.114:8082/detalles_info](http://142.93.14.114:8082/detalles_info)

## Estructura principal

```text
springboot_prograweb/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/noe/spring/actividad1/springboot_prograweb/
│   │   │   ├── SpringbootPrograwebApplication.java
│   │   │   └── controllers/
│   │   │       ├── AcademicoController.java
│   │   │       ├── EjemploController.java
│   │   │       └── ProyectoController.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/detalles_info.html
│   └── test/
└── mvnw
```

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Maven
- Thymeleaf

## Como ejecutar en local

1. Clona el repositorio:

```bash
git clone git@github.com:noeEdwin/SCENact1_t4.git
```

2. Entra a la carpeta:

```bash
cd SCENact1_t4
```

3. Ejecuta la aplicacion:

```bash
./mvnw spring-boot:run
```

4. Abre alguno de estos endpoints:

```text
http://localhost:8080/api/proyecto/nombre
http://localhost:8080/api/prograWeb/materias
http://localhost:8080/api/prograWeb/estado
http://localhost:8080/api/prograWeb/calificaciones
```

## Compilar el proyecto

```bash
./mvnw clean package
```

El archivo generado queda en:

```text
target/springboot_prograweb-0.0.1-SNAPSHOT.jar
```

## Despliegue en VPS

El proyecto fue desplegado en el servidor con:

- **IP:** `142.93.14.114`
- **Puerto:** `8082`
- **Java:** `17`

## Nota

Los endpoints REST principales de esta actividad son `/api/proyecto/nombre`, `/api/prograWeb/materias`, `/api/prograWeb/estado` y `/api/prograWeb/calificaciones`.
