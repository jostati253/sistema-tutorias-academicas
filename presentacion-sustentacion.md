# PRESENTACIÓN DE SUSTENTACIÓN

## Diapositiva 1: Título del proyecto

**Sistema Web de Gestión de Tutorías Académicas para una Institución Educativa**

Curso: Lenguaje de Programación II  
Alumno: Joshua Samuel León Chinchayán  
Modalidad: Trabajo individual  

---

## Diapositiva 2: Problema identificado

En muchas instituciones educativas, el seguimiento de tutorías se realiza mediante registros manuales, hojas de cálculo o documentos físicos.

Esto genera:

- Pérdida de información.
- Duplicidad de datos.
- Demora en consultas.
- Dificultad para generar reportes.
- Poco control del seguimiento académico.

---

## Diapositiva 3: Objetivo general

Desarrollar un sistema web de gestión de tutorías académicas utilizando Java Spring Boot y MySQL, con la finalidad de optimizar el registro, control, consulta y generación de reportes relacionados con el seguimiento académico de los estudiantes.

---

## Diapositiva 4: Objetivos específicos

- Diseñar una base de datos relacional en MySQL.
- Implementar mantenimientos de estudiantes, tutores y horarios.
- Registrar sesiones de tutoría académica.
- Consultar historial de tutorías por estudiante y tutor.
- Generar reportes académicos.
- Exportar reportes PDF usando Jasper Reports.
- Aplicar el patrón MVC con Spring Boot.

---

## Diapositiva 5: Tecnologías utilizadas

- Java 21.
- Spring Boot.
- Spring MVC.
- Spring Data JPA.
- Hibernate.
- Thymeleaf.
- MySQL.
- Maven.
- Jasper Reports.
- Git y GitHub.
- Microsoft Azure.

---

## Diapositiva 6: Arquitectura MVC

El sistema fue desarrollado bajo el patrón Modelo Vista Controlador.

- Modelo: entidades JPA.
- Vista: páginas HTML con Thymeleaf.
- Controlador: clases Controller.
- Repositorio: interfaces JpaRepository.
- Servicio: lógica de negocio.
- Base de datos: MySQL.

---

## Diapositiva 7: Módulos principales

El sistema cuenta con los siguientes módulos:

- Estudiantes.
- Tutores.
- Docentes.
- Aulas.
- Cursos.
- Horarios.
- Sesiones de tutoría.
- Asistencias.
- Notas.
- Tareas.
- Mensajes.
- Justificaciones.
- Usuarios y roles.
- Reportes.

---

## Diapositiva 8: Transacción principal

La transacción principal del sistema es el registro de sesiones de tutoría académica.

Permite guardar:

- Fecha.
- Hora.
- Estudiante.
- Tutor.
- Asistencia.
- Observaciones.
- Estado.

Esta información permite realizar seguimiento académico de cada estudiante.

---

## Diapositiva 9: Consultas implementadas

El sistema permite realizar consultas como:

- Consulta de estudiantes.
- Historial general de tutorías.
- Historial por estudiante.
- Historial por tutor.
- Consulta de asistencias.
- Consulta de notas.
- Consulta de justificaciones.

---

## Diapositiva 10: Reportes implementados

El sistema cuenta con reportes de:

- Estudiantes.
- Tutores.
- Docentes.
- Aulas.
- Cursos.
- Horarios.
- Sesiones.
- Tutorías realizadas.
- Asistencias.
- Notas.
- Justificaciones.

---

## Diapositiva 11: Jasper Reports

Se implementó Jasper Reports para exportar el reporte de tutorías realizadas en formato PDF.

Ruta del reporte:

```text
http://localhost:8081/reportes/pdf/tutorias