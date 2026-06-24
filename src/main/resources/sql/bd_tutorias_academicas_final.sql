CREATE DATABASE  IF NOT EXISTS `bd_tutorias_academicas` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `bd_tutorias_academicas`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: bd_tutorias_academicas
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `asistencia`
--

DROP TABLE IF EXISTS `asistencia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `asistencia` (
  `id_asistencia` int NOT NULL AUTO_INCREMENT,
  `id_estudiante` int NOT NULL,
  `id_aula` int NOT NULL,
  `fecha` date NOT NULL,
  `estado_asistencia` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `observacion` text COLLATE utf8mb4_unicode_ci,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_asistencia`),
  KEY `id_estudiante` (`id_estudiante`),
  KEY `id_aula` (`id_aula`),
  CONSTRAINT `asistencia_ibfk_1` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `asistencia_ibfk_2` FOREIGN KEY (`id_aula`) REFERENCES `aula` (`id_aula`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `asistencia`
--

LOCK TABLES `asistencia` WRITE;
/*!40000 ALTER TABLE `asistencia` DISABLE KEYS */;
INSERT INTO `asistencia` VALUES (1,1,1,'2026-06-10','Presente','Asistió puntualmente a clases.','Registrado'),(2,2,8,'2026-06-10','Tardanza','Ingresó 15 minutos tarde.','Registrado'),(3,3,24,'2026-06-10','Falta Justificada','Presentó justificación por cita médica.','Registrado');
/*!40000 ALTER TABLE `asistencia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `aula`
--

DROP TABLE IF EXISTS `aula`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aula` (
  `id_aula` int NOT NULL AUTO_INCREMENT,
  `nivel` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `grado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `seccion` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `capacidad` int NOT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_aula`)
) ENGINE=InnoDB AUTO_INCREMENT=46 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aula`
--

LOCK TABLES `aula` WRITE;
/*!40000 ALTER TABLE `aula` DISABLE KEYS */;
INSERT INTO `aula` VALUES (1,'Primaria','1ro Primaria','A',35,'Inactivo'),(2,'Primaria','1ro Primaria','B',30,'Activo'),(3,'Primaria','1ro Primaria','C',30,'Activo'),(4,'Primaria','1ro Primaria','D',30,'Activo'),(5,'Primaria','2do Primaria','A',30,'Activo'),(6,'Primaria','2do Primaria','B',30,'Activo'),(7,'Primaria','2do Primaria','C',30,'Activo'),(8,'Primaria','2do Primaria','D',30,'Activo'),(9,'Primaria','3ro Primaria','A',30,'Activo'),(10,'Primaria','3ro Primaria','B',30,'Activo'),(11,'Primaria','3ro Primaria','C',30,'Activo'),(12,'Primaria','3ro Primaria','D',30,'Activo'),(13,'Primaria','4to Primaria','A',30,'Activo'),(14,'Primaria','4to Primaria','B',30,'Activo'),(15,'Primaria','4to Primaria','C',30,'Activo'),(16,'Primaria','4to Primaria','D',30,'Activo'),(17,'Primaria','5to Primaria','A',30,'Activo'),(18,'Primaria','5to Primaria','B',30,'Activo'),(19,'Primaria','5to Primaria','C',30,'Activo'),(20,'Primaria','5to Primaria','D',30,'Activo'),(21,'Primaria','6to Primaria','A',30,'Activo'),(22,'Primaria','6to Primaria','B',30,'Activo'),(23,'Primaria','6to Primaria','C',30,'Activo'),(24,'Primaria','6to Primaria','D',30,'Activo'),(25,'Secundaria','1ro Secundaria','A',35,'Activo'),(26,'Secundaria','1ro Secundaria','B',35,'Activo'),(27,'Secundaria','1ro Secundaria','C',35,'Activo'),(28,'Secundaria','1ro Secundaria','D',35,'Activo'),(29,'Secundaria','2do Secundaria','A',35,'Activo'),(30,'Secundaria','2do Secundaria','B',35,'Activo'),(31,'Secundaria','2do Secundaria','C',35,'Activo'),(32,'Secundaria','2do Secundaria','D',35,'Activo'),(33,'Secundaria','3ro Secundaria','A',35,'Activo'),(34,'Secundaria','3ro Secundaria','B',35,'Activo'),(35,'Secundaria','3ro Secundaria','C',35,'Activo'),(36,'Secundaria','3ro Secundaria','D',35,'Activo'),(37,'Secundaria','4to Secundaria','A',35,'Activo'),(38,'Secundaria','4to Secundaria','B',35,'Activo'),(39,'Secundaria','4to Secundaria','C',35,'Activo'),(40,'Secundaria','4to Secundaria','D',35,'Activo'),(41,'Secundaria','5to Secundaria','A',35,'Activo'),(42,'Secundaria','5to Secundaria','B',35,'Activo'),(43,'Secundaria','5to Secundaria','C',35,'Activo'),(44,'Secundaria','5to Secundaria','D',35,'Activo');
/*!40000 ALTER TABLE `aula` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `curso`
--

DROP TABLE IF EXISTS `curso`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `curso` (
  `id_curso` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nivel` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `area` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_curso`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `curso`
--

LOCK TABLES `curso` WRITE;
/*!40000 ALTER TABLE `curso` DISABLE KEYS */;
INSERT INTO `curso` VALUES (1,'Comunicación','Primaria','Comunicación','Activo'),(2,'Matemática','Primaria','Matemática','Activo'),(3,'Personal Social','Primaria','Ciencias Sociales','Activo'),(4,'Ciencia y Tecnología','Primaria','Ciencia y Tecnología','Activo'),(5,'Arte y Cultura','Primaria','Arte','Activo'),(6,'Educación Física','Primaria','Educación Física','Activo'),(7,'Educación Religiosa','Primaria','Religión','Activo'),(8,'Inglés','Primaria','Idiomas','Activo'),(9,'Lenguaje','Secundaria','Comunicación','Activo'),(10,'Literatura','Secundaria','Comunicación','Activo'),(11,'Razonamiento Verbal','Secundaria','Comunicación','Activo'),(12,'Aritmética','Secundaria','Matemática','Activo'),(13,'Álgebra','Secundaria','Matemática','Activo'),(14,'Geometría','Secundaria','Matemática','Activo'),(15,'Trigonometría','Secundaria','Matemática','Activo'),(16,'Razonamiento Matemático','Secundaria','Matemática','Activo'),(17,'Biología','Secundaria','Ciencias','Activo'),(18,'Química','Secundaria','Ciencias','Activo'),(19,'Física','Secundaria','Ciencias','Activo'),(20,'Historia del Perú','Secundaria','Ciencias Sociales','Activo'),(21,'Historia Universal','Secundaria','Ciencias Sociales','Activo'),(22,'Geografía','Secundaria','Ciencias Sociales','Activo'),(23,'Economía','Secundaria','Ciencias Sociales','Activo'),(24,'Inglés','Secundaria','Idiomas','Activo'),(25,'Francés','Secundaria','Idiomas','Activo'),(26,'Computación','Secundaria','Tecnología','Activo'),(27,'Educación para el Trabajo','Secundaria','Tecnología','Activo');
/*!40000 ALTER TABLE `curso` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `docente`
--

DROP TABLE IF EXISTS `docente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `docente` (
  `id_docente` int NOT NULL AUTO_INCREMENT,
  `nombres` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `apellidos` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nivel` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `curso` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `correo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_docente`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `docente`
--

LOCK TABLES `docente` WRITE;
/*!40000 ALTER TABLE `docente` DISABLE KEYS */;
INSERT INTO `docente` VALUES (1,'Carlos','Ramírez','Secundaria','Matemática','carlos@colegio.edu.pe','Activo');
/*!40000 ALTER TABLE `docente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `estudiante`
--

DROP TABLE IF EXISTS `estudiante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `estudiante` (
  `id_estudiante` int NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nombres` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `apellidos` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `grado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `seccion` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `correo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_estudiante`),
  UNIQUE KEY `codigo` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `estudiante`
--

LOCK TABLES `estudiante` WRITE;
/*!40000 ALTER TABLE `estudiante` DISABLE KEYS */;
INSERT INTO `estudiante` VALUES (1,'EST001','Carlos Eduardo','Ramírez López','4to Secundaria','A','carlos.ramirez@colegio.edu.pe','Activo'),(2,'EST002','María Fernanda','Torres Salazar','5to Secundaria','B','maria.torres@colegio.edu.pe','Activo'),(3,'EST003','Luis Alberto','Gómez Rivera','3ro Secundaria','A','luis.gomez@colegio.edu.pe','Activo');
/*!40000 ALTER TABLE `estudiante` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `horario`
--

DROP TABLE IF EXISTS `horario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `horario` (
  `id_horario` int NOT NULL AUTO_INCREMENT,
  `dia` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `hora_inicio` time NOT NULL,
  `hora_fin` time NOT NULL,
  `aula` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_docente` int NOT NULL,
  PRIMARY KEY (`id_horario`),
  KEY `id_docente` (`id_docente`),
  CONSTRAINT `horario_ibfk_1` FOREIGN KEY (`id_docente`) REFERENCES `docente` (`id_docente`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `horario`
--

LOCK TABLES `horario` WRITE;
/*!40000 ALTER TABLE `horario` DISABLE KEYS */;
INSERT INTO `horario` VALUES (1,'Lunes','08:00:00','09:30:00','3ro Primaria C','Activo',1),(3,'Jueves','08:00:00','09:30:00','5to Primaria A','Activo',1),(4,'Viernes','11:11:00','12:12:00','5to Primaria A','Activo',1);
/*!40000 ALTER TABLE `horario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `justificacion`
--

DROP TABLE IF EXISTS `justificacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `justificacion` (
  `id_justificacion` int NOT NULL AUTO_INCREMENT,
  `id_estudiante` int NOT NULL,
  `id_usuario_solicitante` int NOT NULL,
  `id_usuario_revisor` int DEFAULT NULL,
  `fecha_falta` date NOT NULL,
  `fecha_solicitud` date NOT NULL,
  `motivo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `descripcion` text COLLATE utf8mb4_unicode_ci,
  `estado_justificacion` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `respuesta` text COLLATE utf8mb4_unicode_ci,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_justificacion`),
  KEY `id_estudiante` (`id_estudiante`),
  KEY `id_usuario_solicitante` (`id_usuario_solicitante`),
  KEY `id_usuario_revisor` (`id_usuario_revisor`),
  CONSTRAINT `justificacion_ibfk_1` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `justificacion_ibfk_2` FOREIGN KEY (`id_usuario_solicitante`) REFERENCES `usuario` (`id_usuario`),
  CONSTRAINT `justificacion_ibfk_3` FOREIGN KEY (`id_usuario_revisor`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `justificacion`
--

LOCK TABLES `justificacion` WRITE;
/*!40000 ALTER TABLE `justificacion` DISABLE KEYS */;
INSERT INTO `justificacion` VALUES (1,1,7,3,'2026-06-10','2026-06-11','Cita médica','El estudiante no asistió por una cita médica programada.','Pendiente','En revisión por coordinación académica.','Activo'),(2,2,6,4,'2026-06-09','2026-06-10','Motivo familiar','El estudiante presentó una situación familiar que impidió su asistencia.','Aprobado','Justificación aceptada por el tutor de aula.','Activo'),(3,3,7,3,'2026-06-08','2026-06-09','Salud','El estudiante presentó malestar general.','Rechazado','No se presentó sustento suficiente.','Activo'),(4,1,9,NULL,'3243-03-21','2026-06-24','434d','fdsd','Pendiente','Sin respuesta','Activo');
/*!40000 ALTER TABLE `justificacion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `matricula`
--

DROP TABLE IF EXISTS `matricula`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `matricula` (
  `id_matricula` int NOT NULL AUTO_INCREMENT,
  `id_estudiante` int NOT NULL,
  `id_aula` int NOT NULL,
  `anio_academico` int NOT NULL,
  `fecha_matricula` date NOT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_matricula`),
  KEY `id_estudiante` (`id_estudiante`),
  KEY `id_aula` (`id_aula`),
  CONSTRAINT `matricula_ibfk_1` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `matricula_ibfk_2` FOREIGN KEY (`id_aula`) REFERENCES `aula` (`id_aula`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matricula`
--

LOCK TABLES `matricula` WRITE;
/*!40000 ALTER TABLE `matricula` DISABLE KEYS */;
INSERT INTO `matricula` VALUES (1,1,1,2026,'2026-03-01','Activo'),(2,2,8,2026,'2026-03-01','Activo'),(3,3,24,2026,'2026-03-01','Activo');
/*!40000 ALTER TABLE `matricula` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mensaje`
--

DROP TABLE IF EXISTS `mensaje`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mensaje` (
  `id_mensaje` int NOT NULL AUTO_INCREMENT,
  `id_emisor` int NOT NULL,
  `id_receptor` int NOT NULL,
  `asunto` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `contenido` text COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_envio` date NOT NULL,
  `tipo_mensaje` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado_mensaje` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_mensaje`),
  KEY `id_emisor` (`id_emisor`),
  KEY `id_receptor` (`id_receptor`),
  CONSTRAINT `mensaje_ibfk_1` FOREIGN KEY (`id_emisor`) REFERENCES `usuario` (`id_usuario`),
  CONSTRAINT `mensaje_ibfk_2` FOREIGN KEY (`id_receptor`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mensaje`
--

LOCK TABLES `mensaje` WRITE;
/*!40000 ALTER TABLE `mensaje` DISABLE KEYS */;
INSERT INTO `mensaje` VALUES (1,6,5,'Consulta sobre tarea','Profesor, tengo una duda sobre la tarea de Álgebra.','2026-06-10','Consulta académica','No leído','Activo'),(2,7,4,'Justificación de falta','Buenos días, justifico la falta de mi hijo por cita médica.','2026-06-10','Justificación','No leído','Activo'),(3,5,6,'Respuesta sobre tarea','Revisa los ejercicios del 1 al 5 como ejemplo.','2026-06-10','Respuesta académica','Leído','Activo'),(4,1,5,'asas','dffssd','4566-03-12','Consulta académica','Leído','Activo'),(5,9,3,'asas','vxzxcx','2026-06-24','Académico','Enviado','Activo');
/*!40000 ALTER TABLE `mensaje` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `nota`
--

DROP TABLE IF EXISTS `nota`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `nota` (
  `id_nota` int NOT NULL AUTO_INCREMENT,
  `id_estudiante` int NOT NULL,
  `id_curso` int NOT NULL,
  `id_docente` int NOT NULL,
  `bimestre` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nota` decimal(38,2) DEFAULT NULL,
  `fecha_registro` date NOT NULL,
  `observacion` text COLLATE utf8mb4_unicode_ci,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_nota`),
  KEY `id_estudiante` (`id_estudiante`),
  KEY `id_curso` (`id_curso`),
  KEY `id_docente` (`id_docente`),
  CONSTRAINT `nota_ibfk_1` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `nota_ibfk_2` FOREIGN KEY (`id_curso`) REFERENCES `curso` (`id_curso`),
  CONSTRAINT `nota_ibfk_3` FOREIGN KEY (`id_docente`) REFERENCES `docente` (`id_docente`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `nota`
--

LOCK TABLES `nota` WRITE;
/*!40000 ALTER TABLE `nota` DISABLE KEYS */;
INSERT INTO `nota` VALUES (5,1,12,1,'Primer Bimestre',16.50,'2026-06-10','Buen desempeño académico en Aritmética.','Registrado'),(6,2,13,1,'Primer Bimestre',14.00,'2026-06-10','Debe reforzar algunos temas de Álgebra.','Registrado'),(7,3,10,1,'Primer Bimestre',17.00,'2026-06-10','Participa activamente en Literatura.','Registrado');
/*!40000 ALTER TABLE `nota` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rol`
--

DROP TABLE IF EXISTS `rol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rol` (
  `id_rol` int NOT NULL AUTO_INCREMENT,
  `nombre_rol` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_rol`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rol`
--

LOCK TABLES `rol` WRITE;
/*!40000 ALTER TABLE `rol` DISABLE KEYS */;
INSERT INTO `rol` VALUES (1,'Administrador'),(2,'Director'),(3,'Coordinador Académico'),(4,'Tutor de Aula'),(5,'Docente de Curso'),(6,'Estudiante'),(7,'Padre de Familia'),(8,'Consulta');
/*!40000 ALTER TABLE `rol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sesion_tutoria`
--

DROP TABLE IF EXISTS `sesion_tutoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sesion_tutoria` (
  `id_sesion` int NOT NULL AUTO_INCREMENT,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `asistencia` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_estudiante` int NOT NULL,
  `id_tutor` int NOT NULL,
  PRIMARY KEY (`id_sesion`),
  KEY `id_estudiante` (`id_estudiante`),
  KEY `id_tutor` (`id_tutor`),
  CONSTRAINT `sesion_tutoria_ibfk_1` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `sesion_tutoria_ibfk_2` FOREIGN KEY (`id_tutor`) REFERENCES `tutor` (`id_tutor`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sesion_tutoria`
--

LOCK TABLES `sesion_tutoria` WRITE;
/*!40000 ALTER TABLE `sesion_tutoria` DISABLE KEYS */;
INSERT INTO `sesion_tutoria` VALUES (1,'2026-06-04','08:00:00','Asistió','El estudiante mostró avances en su organización académica.','Registrado',1,1),(2,'2026-06-02','10:00:00','Tardanza','Se reforzaron estrategias de estudio para Matemática.','Registrado',2,2),(3,'2026-06-04','10:00:00','Asistió','buen trabajo','Registrado',3,2);
/*!40000 ALTER TABLE `sesion_tutoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tarea`
--

DROP TABLE IF EXISTS `tarea`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tarea` (
  `id_tarea` int NOT NULL AUTO_INCREMENT,
  `id_curso` int NOT NULL,
  `id_docente` int NOT NULL,
  `titulo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `descripcion` text COLLATE utf8mb4_unicode_ci,
  `fecha_publicacion` date NOT NULL,
  `fecha_entrega` date NOT NULL,
  `estado_tarea` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_tarea`),
  KEY `id_curso` (`id_curso`),
  KEY `id_docente` (`id_docente`),
  CONSTRAINT `tarea_ibfk_1` FOREIGN KEY (`id_curso`) REFERENCES `curso` (`id_curso`),
  CONSTRAINT `tarea_ibfk_2` FOREIGN KEY (`id_docente`) REFERENCES `docente` (`id_docente`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tarea`
--

LOCK TABLES `tarea` WRITE;
/*!40000 ALTER TABLE `tarea` DISABLE KEYS */;
INSERT INTO `tarea` VALUES (1,12,1,'Práctica de Aritmética','Resolver los ejercicios del 1 al 20 del material entregado.','2026-06-10','2026-06-15','Pendiente','Activo'),(2,13,1,'Trabajo de Álgebra','Desarrollar una hoja de ejercicios sobre ecuaciones lineales.','2026-06-10','2026-06-16','Pendiente','Activo'),(3,10,1,'Análisis literario','Leer el texto asignado y presentar un resumen crítico.','2026-06-10','2026-06-17','Pendiente','Activo');
/*!40000 ALTER TABLE `tarea` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tutor`
--

DROP TABLE IF EXISTS `tutor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tutor` (
  `id_tutor` int NOT NULL AUTO_INCREMENT,
  `nombres` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `apellidos` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `especialidad` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `nivel` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `grado_asignado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `seccion_asignada` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `correo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_tutor`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tutor`
--

LOCK TABLES `tutor` WRITE;
/*!40000 ALTER TABLE `tutor` DISABLE KEYS */;
INSERT INTO `tutor` VALUES (1,'Ana Patricia','Mendoza Flores','Tutoría Académica','Primaria','3ro Primaria','C','ana.mendoza@colegio.edu.pe','Activo'),(2,'Roberto Carlos','Vargas Ríos','Tutoría Académica','Secundaria','1ro Secundaria','A','roberto.vargas@colegio.edu.pe','Activo');
/*!40000 ALTER TABLE `tutor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nombre_usuario` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `clave` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_rol` int NOT NULL,
  `id_estudiante` int DEFAULT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `nombre_usuario` (`nombre_usuario`),
  KEY `id_rol` (`id_rol`),
  KEY `fk_usuario_estudiante` (`id_estudiante`),
  CONSTRAINT `fk_usuario_estudiante` FOREIGN KEY (`id_estudiante`) REFERENCES `estudiante` (`id_estudiante`),
  CONSTRAINT `usuario_ibfk_1` FOREIGN KEY (`id_rol`) REFERENCES `rol` (`id_rol`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'admin','123456','Activo',1,NULL),(2,'director01','123456','Activo',2,NULL),(3,'coordinador01','123456','Activo',3,NULL),(4,'tutor01','123456','Activo',4,NULL),(5,'docente01','123456','Activo',5,NULL),(6,'alumno01','123456','Activo',6,NULL),(7,'padre01','123456','Activo',7,NULL),(8,'consulta01','123456','Activo',8,NULL),(9,'carlos','123456','Activo',6,1),(10,'padrecarlos','123456','Activo',7,1),(11,'maria','123456','Activo',6,2),(12,'padremaria','123456','Activo',7,2),(13,'luis','123456','Activo',6,3),(14,'padreluis','123456','Activo',7,3);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-24 17:20:08
