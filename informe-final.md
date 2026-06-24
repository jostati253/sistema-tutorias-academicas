# INFORME FINAL DEL PROYECTO

## Sistema Web de Gestión de Tutorías Académicas para una Institución Educativa

**Curso:** Lenguaje de Programación II  
**Alumno:** Joshua Samuel León Chinchayán  
**Modalidad:** Trabajo individual  
**Tecnologías:** Java, Spring Boot, Thymeleaf, JPA, Hibernate, MySQL, Jasper Reports, GitHub y Azure.

## 1. Descripción del proyecto

El proyecto consiste en el desarrollo de un sistema web para gestionar tutorías académicas dentro de una institución educativa. El sistema permite administrar estudiantes, tutores, docentes, aulas, cursos, horarios, sesiones de tutoría, asistencias, notas, tareas, mensajes, justificaciones, usuarios, roles y reportes.

La finalidad principal es centralizar la información académica y mejorar el seguimiento de los estudiantes mediante registros ordenados, consultas y reportes.

## 2. Problema identificado

Muchas instituciones educativas realizan el seguimiento de tutorías mediante hojas de cálculo, documentos físicos o registros manuales. Esto genera pérdida de información, duplicidad de datos, demora en consultas y dificultad para elaborar reportes.

Por ello, se propone un sistema web que permita registrar, consultar y reportar información académica de manera rápida, segura y organizada.

## 3. Objetivo general

Desarrollar un sistema web de gestión de tutorías académicas utilizando Java Spring Boot y MySQL, con la finalidad de optimizar el registro, control, consulta y generación de reportes relacionados con el seguimiento académico de los estudiantes.

## 4. Objetivos específicos

1. Diseñar una base de datos relacional en MySQL.
2. Implementar mantenimientos para estudiantes, tutores y horarios.
3. Desarrollar consultas e historial de tutorías.
4. Implementar reportes académicos y exportación PDF con Jasper Reports.
5. Aplicar el patrón MVC usando Spring Boot, JPA, Hibernate y Thymeleaf.
6. Gestionar el proyecto con GitHub y preparar el despliegue.

## 5. Alcance del sistema

El sistema incluye:

- Registro de estudiantes.
- Registro de tutores.
- Registro de docentes.
- Registro de aulas, cursos y horarios.
- Registro de sesiones de tutoría.
- Registro de asistencias, notas, tareas, mensajes y justificaciones.
- Gestión de usuarios y roles.
- Consulta de historial de tutorías.
- Reportes académicos.
- Exportación PDF con Jasper Reports.
- Script SQL final.
- Diagramas UML.

## 6. Roles del sistema

- Administrador.
- Tutor.
- Usuario de consulta.
- Estudiante.
- Padre de familia.

## 7. Casos de uso principales

- Iniciar sesión.
- Gestionar estudiantes.
- Gestionar tutores.
- Gestionar horarios.
- Registrar sesión de tutoría.
- Consultar historial de tutorías.
- Generar reporte de tutorías realizadas.
- Generar reporte de asistencia por estudiante.
- Exportar reporte PDF con Jasper Reports.

## 8. Arquitectura del sistema

El sistema aplica el patrón Modelo Vista Controlador.

- Modelo: entidades JPA.
- Vista: páginas HTML con Thymeleaf.
- Controlador: clases Controller de Spring MVC.
- Repositorio: interfaces JpaRepository.
- Servicio: lógica de negocio.
- Base de datos: MySQL.

## 9. Base de datos

La base de datos utilizada es:

```text
bd_tutorias_academicas