CREATE DATABASE  IF NOT EXISTS `compraventa` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `compraventa`;
-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: compraventa
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `beneficiarios`
--

DROP TABLE IF EXISTS `beneficiarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `beneficiarios` (
  `AñoContrato` int NOT NULL,
  `Siglas` varchar(3) NOT NULL,
  `FechaNacimiento` varchar(10) NOT NULL,
  `DiferenciadorContrato` char(1) NOT NULL,
  `Telefono` bigint DEFAULT NULL,
  `Nombre` varchar(50) DEFAULT NULL,
  `ApellidoP` varchar(30) DEFAULT NULL,
  `ApellidoM` varchar(30) DEFAULT NULL,
  `Parentesco` varchar(20) DEFAULT NULL,
  `FechaNacimientoBeneficiario` varchar(10) DEFAULT NULL,
  `CURP` varchar(4) DEFAULT NULL,
  `CURP_FECHA` varchar(10) DEFAULT NULL,
  `CURP_SEXO` char(1) DEFAULT NULL,
  `CURP_ESTADO` varchar(2) DEFAULT NULL,
  `CURP_ConsoHomo` varchar(15) DEFAULT NULL,
  `Domicilio_Calle` varchar(50) DEFAULT NULL,
  `Domicilio_Numero` varchar(105) DEFAULT NULL,
  `Domicilio_Col` varchar(50) DEFAULT NULL,
  `Domicilio_Ciudad` varchar(50) DEFAULT NULL,
  `Domicilio_Estado` varchar(50) DEFAULT NULL,
  `Correo_Nicname` varchar(20) DEFAULT NULL,
  `Correo_Direccion` varchar(105) DEFAULT NULL,
  PRIMARY KEY (`AñoContrato`,`Siglas`,`FechaNacimiento`,`DiferenciadorContrato`),
  CONSTRAINT `beneficiarios_ibfk_1` FOREIGN KEY (`AñoContrato`, `Siglas`, `FechaNacimiento`, `DiferenciadorContrato`) REFERENCES `contratos` (`AñoContrato`, `Siglas`, `FechaNacimiento`, `DiferenciadorContrato`),
  CONSTRAINT `Check_Sexo` CHECK (((`CURP_SEXO` is null) or (`CURP_SEXO` in (_utf8mb4'M',_utf8mb4'H')))),
  CONSTRAINT `Fechass` CHECK ((regexp_like(`FechaNacimiento`,_utf8mb4'^[0-9]{4}/[0-9]{2}/[0-9]{2}$') and (str_to_date(`FechaNacimiento`,_utf8mb4'%Y/%m/%d') is not null))),
  CONSTRAINT `Fechass2` CHECK (((`FechaNacimientoBeneficiario` is null) or (regexp_like(`FechaNacimientoBeneficiario`,_utf8mb4'^[0-9]{2}/[0-9]{2}/[0-9]{4}$') and (str_to_date(`FechaNacimientoBeneficiario`,_utf8mb4'%d/%m/%Y') is not null)))),
  CONSTRAINT `Fechass3` CHECK (((`CURP_FECHA` is null) or (regexp_like(`CURP_FECHA`,_utf8mb4'^[0-9]{2}/[0-9]{2}/[0-9]{2}$') and (str_to_date(`CURP_FECHA`,_utf8mb4'%d/%m/%y') is not null))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `beneficiarios`
--

LOCK TABLES `beneficiarios` WRITE;
/*!40000 ALTER TABLE `beneficiarios` DISABLE KEYS */;
INSERT INTO `beneficiarios` VALUES (2007,'LPJ','1975/04/10','A',3398563214,'Maria','Perez','Hernandez','Madre','29/10/1955','PEHM','29/10/55','M','JC','RRC07','Patria','305',NULL,'Prados Providencia','Guadalajara','Jalisco','Mariperez@gmail.com'),(2008,'RSA','1990/12/25','A',5521478963,'Carlos','Ramirez','Sanchez','Hermano','26/03/1975','RASC','26/03/75','H','DF','MNL05','Campeche','98',NULL,'Condesa','Ciudad de México','CDMX','carlosRS@gmail.com'),(2008,'RSA','1990/12/25','B',5578965412,'Laura','Sánchez','Gómez','Madre','13/08/1962','SAGL','13/08/62','M','DF','RRR03','Campeche','98',NULL,'Condesa','Ciudad de México','CDMX','Laura@gmail.com'),(2009,'RMG','1983/05/22','A',8145670923,'Mariana','Ramirez','Torres','Esposa','30/11/1985','GOTM','30/11/85','M','NL','PSL04','Padre Mier','310',NULL,'Centro','Monterrey','Nuevo León','mariana.gomez@gmail.com'),(2009,'RMG','1983/05/22','B',8111223344,'Ricardo','Gómez','Torres','Hijo','14/07/2000','GTR0','14/07/00','H','NL','NRD04','Padre Mier','310',NULL,'Centro','Monterrey','Nuevo León','ricardo.jr@email.com'),(2009,'RMG','1983/05/22','C',8122334455,'Juan Manuel','Gómez','García','Padre','18/01/1955','GGJM','18/01/55','H','NL','NRN05','Allende','150',NULL,'Centro','Monterrey','Nuevo León','juan.gomez@email.com'),(2010,'DRM','1988/05/30','A',8154781269,'Ricardo','Diaz','Soto','Padre','18/04/1967','DISR','18/04/67','H','NL','ZRCKP2','Lázaro Cárdenas','730',NULL,'Residencial San Agustín','Monterrey','Nuevo León','SotoDiaz@gmail.com'),(2010,'DRM','1988/05/30','B',8196321457,'Diego','Díaz','Ruiz','Hermano','07/07/1995','DIRD','07/07/95','H','NL','ZRG05','Lázaro Cárdenas','730',NULL,'Residencial San Agustín','Monterrey','Nuevo León','diego.diaz@gmail.com'),(2010,'DRM','1988/05/30','C',8123456789,'Laura','Ruiz','González','Madre','22/08/1978','RUGL','22/08/78','M','NL','ZNR02','Lázaro Cárdenas','730',NULL,'Residencial San Agustín','Monterrey','Nuevo León','laura.ruiz@mail.com'),(2011,'CHH','1986/09/12','A',5532145687,'Daniel','Cruz','Hernández','Hijo','25/05/2003','CUHD','25/05/03','H','DF','RRL01','Xola','159',NULL,'Álamos','Ciudad de México','CDMX','danielcruz@gmail.com'),(2011,'CHH','1986/09/12','B',5590909090,'Ana Sofía','Cruz','Hernández','Hija','05/04/2005','CHRA','05/04/05','M','DF','NSN02','Xola','159',NULL,'Álamos','Ciudad de México','CDMX','ana.cruz@email.com'),(2012,'MGL','1982/03/15','A',5523698741,'Sofía','Martinez','Ramirez','Hija','14/02/2008','MARS','08/02/14','M','DF','RZF09','Donceles','150',NULL,'Centro Histórico','Ciudad de México','CDMX','Sofim@gmail.com'),(2012,'MGL','1982/03/15','B',5547896521,'Rodrigo','Martinez','Perez','Padre','17/06/1950','MAPR','17/06/50','H','DF','RRD08','Donceles','150',NULL,'Centro Histórico','Ciudad de México','CDMX','Rodrigo@gmail.com'),(2012,'MGL','1982/03/15','C',5532587412,'Elena','González','López','Madre','05/09/1952','GOLE','05/09/52','M','DF','RRL02','Donceles','150',NULL,'Centro Histórico','Ciudad de México','CDMX','elena@gmail.com'),(2013,'MCV','1995/09/07','A',3378549231,'Fernanda','Morales','Cabrera','Hermana','19/01/1992','MOCF','19/01/92','M','JC','NRL07','Juárez','456',NULL,'Americana','Guadalajara','Jalisco','fernandamc@gmail.com'),(2014,'RML','1993/11/18','A',7223014579,'Andrea','Reyes','Mendoza','Hermana','10/08/1990','REMA','10/08/90','M','DF','NRN02','Benito Juárez','45',NULL,'Centro','Toluca','Estado de México','andrea.reyes@gmail.com'),(2014,'RML','1993/11/18','B',5587654321,'Teresa','Mendoza','Rios','Madre','12/06/1965','MERT','12/06/65','M','DF','RRS08','Morelos','120',NULL,'Centro','Toluca','Estado de México','teresa@email.com'),(2017,'PRX','2004/04/04','A',3329994411,'María Elena','Roldán','Díaz','Hermana','18/07/2000','RODM','18/07/00','M','JC','LRN03','Av. Patria','765',NULL,'Jardines Universidad','Zapopan','Jalisco','maria@gmail.com'),(2017,'PRX','2004/04/04','B',3337778899,'Lucía','Palacios','Medina','Abuela','03/02/1955','PAML','03/02/55','M','JC','LMC02','Tulipanes','45',NULL,'Ciudad del Sol','Zapopan','Jalisco','lucia.palacios55@hotmail.com'),(2018,'RGV','2002/10/12','A',8166778844,'Carolina','Garcia','López','Tía','22/11/1980','GALC','22/11/80','M','NL','RPR06','Fresno','58',NULL,'Cumbres 4to sector','Monterrey','Nuevo León','carolina.G@yahoo.com'),(2018,'RGV','2002/10/12','B',8151117766,'José Miguel','Ramirez','Perez','Padre','09/01/1973','RAPJ','09/01/73','H','NL','RZS04','Sauce','290',NULL,'Cumbres Elite','Monterrey','Nuevo León','jose.ramirez73@gmail.com'),(2019,'ACD','2001/05/01','A',8133442211,'Laura','Cano','Torres','Madre','15/03/1976','CATL','15/03/76','M','NL','LRR03','Calle Magnolia','134',NULL,'Mitras Centro','Monterrey','Nuevo León','laura.c@gmail.com'),(2019,'BRA','1988/05/04','A',3341268894,'Luis Alberto','Betancourt','Torres','Padre','23/11/1965','BETL','23/11/65','H','JC','TRS01','Acueducto','1021',NULL,'Jardines del Country','Guadalajara','Jalisco','luis.betancourt65@hotmail.com'),(2019,'BRA','1988/05/04','B',3336627965,'Fabricio','Martinez','Martínez','Esposo','14/12/1987','MAMF','14/12/87','H','DF','RRB08','Ontario','256',NULL,'Providencia 1ª Sección','Guadalajara','Jalisco','fmartinez@hotmail.com'),(2020,'JHR','2003/11/28','A',3372113344,'Martín','Jimenez','Soto','Hermano','05/06/1999','JISM','05/06/99','H','JC','LRT09','Pedro Moreno','1210',NULL,'Americana','Guadalajara','Jalisco','martin.jimenez99@gmail.com'),(2020,'JHR','2003/11/28','B',3362221133,'Teresa','Huerta','Medina','Madre','27/05/1974','HUTT','27/05/74','M','JC','LDR01','Pedro Moreno','1210',NULL,'Americana','Guadalajara','Jalisco','teresa.huerta74@yahoo.com'),(2021,'CVE','1992/03/17','A',5536812045,'María Guadalupe','Ventura','Herrera','Madre','10/05/1968','VEHM','10/05/68','M','DF','RRR07','Insurgentes Norte','725',NULL,'Lindavista','Gustavo A. Madero','CDMX','maria.ventura68@gmail.com'),(2023,'FMM','2005/07/08','A',5578904563,'Carlos','Fernandez','Rojas','Padre','15/11/1978','FERO','15/11/78','H','DF','JSR05','Av de las Minas','10',NULL,'Xalpa','Iztapalapa','CDMX','cfer1978@gmail.com'),(2023,'FMM','2005/07/08','B',5571206963,'Estefania','Hernandez','Maya','Madre','05/10/1980','HEME','05/10/80','M','DF','JXR15','Av de las Minas','10',NULL,'Xalpa','Iztapalapa','CDMX','Maya78@gmail.com'),(2023,'FMM','2005/07/08','C',5545678901,'Ana Sofía','Fernandez','Maya','Hermana','15/09/2007','FEAA','15/09/07','M','DF','RNS05','Av de las Minas','10',NULL,'Xalpa','Iztapalapa','CDMX','ana.fernandez@gmail.com'),(2023,'NLZ','1993/06/15','A',8136751240,'Diego Armando','Loyola','Vargas','Hermano','30/09/1995','LOVD','30/09/95','H','NL','VRG06','Lincoln','345',NULL,'Cumbres 4º Sector','Monterrey','Nuevo León','diego.loy@gmail.com'),(2023,'NLZ','1993/06/15','B',8128593704,'Sofia','Navarrete','Loyola','Hermana','12/08/2004','NALS','12/08/04','M','DF','VYFA0','Lincoln','345',NULL,'Cumbres 4º Sector','Monterrey','Nuevo León','sofindgr@gmail.com'),(2023,'SVD','2005/08/24','A',5567891234,'Laura','Ramirez','Vilchis','Madre','22/07/1987','RAVL','22/07/85','M','DF','LLR09','Carranza','4',NULL,'Progresista','Iztapalapa','CDMX','laurasv@outlook.com'),(2023,'SVD','2005/08/24','B',5545241234,'Oscar','Salgado','Torres','Padre','12/04/1985','SATO','12/04/85','H','DF','LLR12','Carranza','4',NULL,'Progresista','Iztapalapa','CDMX','Oscar@outlook.com'),(2024,'ACE','1991/07/22','A',5547293168,'Sandra Beatriz','Cornejo','Morales','Tía','07/08/1974','COMS','07/08/74','M','DF','MRL04','Campeche','110',NULL,'Hipódromo','Cuauhtémoc','CDMX','sandra.c@outlook.com'),(2024,'MRE','2005/03/16','A',5589012345,'Ana','Romo','Hernandez','Madre','10/02/1989','ROHA','10/02/89','M','DF','MRN03','José María Pino Suárez','S/N',NULL,'Centro Histórico','Cuauhtémoc','CDMX','anaromo@yahoo.com'),(2024,'MRE','2005/03/16','B',5589012345,'Ernesto','Mendoza','Martinez','Padre','11/11/1983','MEME','11/11/83','H','DF','MRN08','José María Pino Suárez','S/N',NULL,'Centro Histórico','Cuauhtémoc','CDMX','Mendz066@yahoo.com'),(2025,'BMC','2005/06/04','A',5590123456,'Ricardo','Bernal','Díaz','Padre','05/12/1979','BEDR','05/12/79','H','DF','RZC08','Felipe Angeles','174',NULL,'Francisco Villa','Iztapalapa','CDMX','ricbernal@hotmail.com'),(2025,'BMC','2005/06/04','B',5590123456,'Margarita','Gatica','Martinez','Madre','25/12/1985','MAGM','25/12/85','M','DF','RZC07','Felipe Angeles','174',NULL,'Francisco Villa','Iztapalapa','CDMX','margarita@hotmail.com');
/*!40000 ALTER TABLE `beneficiarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `compras`
--

DROP TABLE IF EXISTS `compras`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `compras` (
  `NumC` int NOT NULL AUTO_INCREMENT,
  `FechaHoraP` datetime DEFAULT NULL,
  `FechaHoraE` datetime DEFAULT NULL,
  `TipoPago` varchar(15) DEFAULT NULL,
  `Subtotal` decimal(7,2) DEFAULT NULL,
  `IVA` decimal(7,2) DEFAULT NULL,
  `Total` decimal(7,2) DEFAULT NULL,
  `Proveedores_RFC` varchar(13) DEFAULT NULL,
  PRIMARY KEY (`NumC`),
  KEY `Proveedores_RFC` (`Proveedores_RFC`),
  CONSTRAINT `compras_ibfk_1` FOREIGN KEY (`Proveedores_RFC`) REFERENCES `proveedores` (`RFC`)
) ENGINE=InnoDB AUTO_INCREMENT=990089 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `compras`
--

LOCK TABLES `compras` WRITE;
/*!40000 ALTER TABLE `compras` DISABLE KEYS */;
INSERT INTO `compras` VALUES (1050,'2022-01-20 00:00:00','2022-01-21 00:00:00','Efectivo',2198.28,351.72,2550.00,'CCF911030'),(1119,'2022-01-15 00:00:00','2022-01-15 00:00:00','Transferencia',1482.76,237.24,1720.00,'CPC650101'),(990088,'2025-09-21 17:36:39','2025-09-21 17:36:39','Efectivo',1000.00,160.00,1160.00,NULL);
/*!40000 ALTER TABLE `compras` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `marcas`
--

DROP TABLE IF EXISTS `marcas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `marcas` (
  `IdMarca` varchar(5) NOT NULL,
  `Descripcion` varchar(20) DEFAULT NULL,
  `Vigente` tinyint DEFAULT NULL,
  PRIMARY KEY (`IdMarca`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `marcas`
--

LOCK TABLES `marcas` WRITE;
/*!40000 ALTER TABLE `marcas` DISABLE KEYS */;
INSERT INTO `marcas` VALUES ('Fs1','CocaCola',1),('Fs2','DelValle',1),('Fs3','Fanta',1),('Ps1','Quaker',1),('Ps2','Mafer',1),('Ps3','Ruffles',1),('Ps4','Sabritas',1),('Ps5','Marias',1),('Ps6','Emperador',1),('Ps7','Pepsi',1);
/*!40000 ALTER TABLE `marcas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personal`
--

DROP TABLE IF EXISTS `personal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personal` (
  `NumSS` int NOT NULL,
  `Nombre` varchar(45) DEFAULT NULL,
  `ApePaterno` varchar(45) DEFAULT NULL,
  `ApeMaterno` varchar(45) DEFAULT NULL,
  `TelPersonal` bigint DEFAULT NULL,
  `TelCasa` bigint DEFAULT NULL,
  `FechaContrato` date DEFAULT NULL,
  `FrecuenciaPago` varchar(15) DEFAULT NULL,
  `SueldoBase` decimal(7,2) DEFAULT NULL,
  `H_entrada` time DEFAULT NULL,
  `H_salida` time DEFAULT NULL,
  `Puesto` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`NumSS`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personal`
--

LOCK TABLES `personal` WRITE;
/*!40000 ALTER TABLE `personal` DISABLE KEYS */;
INSERT INTO `personal` VALUES (154,'Jonathan','Romero','Morales',5568953711,5521575692,'2017-03-16','Semana',1500.00,'07:35:32','15:30:00','Gerente'),(167,'Hilda','Guzmán','Reyes',5555456789,5521572456,'2015-05-16','Semana',1200.00,'07:35:30','12:36:19','Ayudante'),(321,'Erendira','Del Valle','Merino',5555123456,5521573520,'1995-01-01','Quincena',3000.00,'07:35:31','10:36:19','Administrador'),(456,'Luis','Garcia','Becerril',5555234567,5521571234,'1995-01-01','Quincena',3000.00,'07:35:31','15:36:19','Administrador'),(687,'Veronica','Ordoñes','Flores',5555001234,5521579874,'2010-07-01','Semana',1000.00,'07:35:31','09:36:19','Ayudante'),(897,'Cristina','Monroy','Jimenez',5555345678,5521571265,'2016-01-16','Semana',1200.00,'07:35:31','16:36:19','Ayudante');
/*!40000 ALTER TABLE `personal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `prodsmasvendidos`
--

DROP TABLE IF EXISTS `prodsmasvendidos`;
/*!50001 DROP VIEW IF EXISTS `prodsmasvendidos`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `prodsmasvendidos` AS SELECT 
 1 AS `CodProd`,
 1 AS `DescripC`,
 1 AS `PrecioV`,
 1 AS `Total_Prod`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `productos`
--

DROP TABLE IF EXISTS `productos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productos` (
  `CodProd` int NOT NULL AUTO_INCREMENT,
  `DescripL` varchar(45) DEFAULT NULL,
  `DescripC` varchar(20) DEFAULT NULL,
  `PrecioV` decimal(7,2) DEFAULT NULL,
  `Existencias` int DEFAULT NULL,
  `StockMin` int DEFAULT NULL,
  `StockMax` int DEFAULT NULL,
  `Oferta` tinyint DEFAULT NULL,
  `Vigente` bit(1) DEFAULT NULL,
  `IdMarca` varchar(5) DEFAULT NULL,
  PRIMARY KEY (`CodProd`),
  KEY `IdMarca` (`IdMarca`),
  CONSTRAINT `productos_ibfk_1` FOREIGN KEY (`IdMarca`) REFERENCES `marcas` (`IdMarca`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productos`
--

LOCK TABLES `productos` WRITE;
/*!40000 ALTER TABLE `productos` DISABLE KEYS */;
INSERT INTO `productos` VALUES (1,'Pan tostado clásico','Pan T Clásico',35.00,8,1,10,1,_binary '',NULL),(2,'Pan integral grande','Pan Int Grnd',45.00,4,1,10,1,_binary '',NULL),(3,'Roles de canela glaseados','Roles Glas',25.00,5,1,10,0,_binary '',NULL),(4,'Panquecitos con chispas sabor chocolate','Panques Chispas Choc',25.00,5,1,10,0,_binary '',NULL),(5,'Donitas espolvoreadas','Donas Espolv',20.00,6,1,10,0,_binary '',NULL),(6,'Coca cola sabor original 235 ml botella de v','CocaCola vidrio 235',10.00,20,1,10,1,_binary '',NULL),(7,'Coca cola sabor original 600 ml no retornable','CocaCola 600',15.00,15,1,10,1,_binary '',NULL),(8,'Fanta sabor naranja 354 ml lata','Fanta lata',13.00,30,1,10,0,_binary '',NULL),(9,'Coca cola light 354 ml lata','CocaCola L lata',13.00,10,1,10,NULL,_binary '\0',NULL),(10,'Coca cola light 600 ml no retornable','CocaCola L 600',15.00,20,1,10,0,_binary '\0',NULL),(11,'Papas Sabritas adobadas 170 gr','PapasAdibadas ch',15.00,15,1,10,1,_binary '\0',NULL),(12,'Fritos limón 180 gr','Fritos ch',15.00,16,1,10,NULL,_binary '\0',NULL),(13,'Rufles de queso 200 gr','RuflesQ ch',15.00,17,1,10,NULL,_binary '\0',NULL),(14,'Churrumais 200 gr','Churrumais ch',15.00,18,1,10,NULL,_binary '\0',NULL),(15,'Gamesa Emperador de chocolate 200gr','Emperador choc ch',20.00,5,1,10,0,_binary '\0',NULL),(16,'Gamesa Emperador piruetas limón 200gr','Emperador limón ch',20.00,6,1,10,1,_binary '\0',NULL),(21,'Boing de 250 ml sabor manzana','Boing ¼ Manzana',10.00,0,0,150,0,NULL,NULL),(22,'Boing de 250 ml sabor mango','Boing ¼ Mango',10.00,0,0,150,0,NULL,NULL);
/*!40000 ALTER TABLE `productos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productosc`
--

DROP TABLE IF EXISTS `productosc`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productosc` (
  `Cantidad` int DEFAULT NULL,
  `PrecioC` decimal(7,2) DEFAULT NULL,
  `Subtotal_Prod` decimal(7,2) DEFAULT NULL,
  `Compras_NumC` int NOT NULL,
  `Productos_CodProd` int NOT NULL,
  PRIMARY KEY (`Compras_NumC`,`Productos_CodProd`),
  KEY `Productos_CodProd` (`Productos_CodProd`),
  CONSTRAINT `productosc_ibfk_1` FOREIGN KEY (`Compras_NumC`) REFERENCES `compras` (`NumC`),
  CONSTRAINT `productosc_ibfk_2` FOREIGN KEY (`Productos_CodProd`) REFERENCES `productos` (`CodProd`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productosc`
--

LOCK TABLES `productosc` WRITE;
/*!40000 ALTER TABLE `productosc` DISABLE KEYS */;
INSERT INTO `productosc` VALUES (50,7.00,350.00,1050,6),(50,12.00,600.00,1050,7),(50,10.00,500.00,1050,8),(50,10.00,500.00,1050,9),(50,12.00,600.00,1050,10),(20,13.00,260.00,1119,11),(20,13.00,260.00,1119,12),(20,13.00,260.00,1119,13),(20,13.00,260.00,1119,14),(20,17.00,340.00,1119,15),(20,17.00,340.00,1119,16),(100,5.00,500.00,990088,21),(100,5.00,500.00,990088,22);
/*!40000 ALTER TABLE `productosc` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productosv`
--

DROP TABLE IF EXISTS `productosv`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productosv` (
  `Cantidad` int DEFAULT NULL,
  `PrecioV` decimal(7,2) DEFAULT NULL,
  `Subtotal_Prod` decimal(7,2) DEFAULT NULL,
  `Ventas_NumV` int NOT NULL,
  `Productos_CodProd` int NOT NULL,
  PRIMARY KEY (`Ventas_NumV`,`Productos_CodProd`),
  KEY `Productos_CodProd` (`Productos_CodProd`),
  CONSTRAINT `productosv_ibfk_1` FOREIGN KEY (`Ventas_NumV`) REFERENCES `ventas` (`NumV`),
  CONSTRAINT `productosv_ibfk_2` FOREIGN KEY (`Productos_CodProd`) REFERENCES `productos` (`CodProd`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productosv`
--

LOCK TABLES `productosv` WRITE;
/*!40000 ALTER TABLE `productosv` DISABLE KEYS */;
INSERT INTO `productosv` VALUES (1,35.00,35.00,1,1),(2,25.00,40.00,1,3),(3,13.00,39.00,1,8),(1,45.00,45.00,2,2),(2,20.00,40.00,2,5),(2,25.00,50.00,3,4),(1,35.00,35.00,4,1),(3,25.00,60.00,4,3),(3,10.00,30.00,4,6),(4,15.00,60.00,4,7);
/*!40000 ALTER TABLE `productosv` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `proveedores`
--

DROP TABLE IF EXISTS `proveedores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `proveedores` (
  `RFC` varchar(13) NOT NULL,
  `NomEmpresa` varchar(45) DEFAULT NULL,
  `NombreRepresentante` varchar(45) DEFAULT NULL,
  `ApeP_Representante` varchar(45) DEFAULT NULL,
  `TelContacto` bigint DEFAULT NULL,
  `DiaPedido` varchar(15) DEFAULT NULL,
  `DiaEntrega` varchar(15) DEFAULT NULL,
  `TipoPago` varchar(45) DEFAULT NULL,
  `Calle` varchar(20) DEFAULT NULL,
  `Num` int DEFAULT NULL,
  `CP` int DEFAULT NULL,
  `Colonia` varchar(20) DEFAULT NULL,
  `Alcaldia` varchar(20) DEFAULT NULL,
  `Estado` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`RFC`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `proveedores`
--

LOCK TABLES `proveedores` WRITE;
/*!40000 ALTER TABLE `proveedores` DISABLE KEYS */;
INSERT INTO `proveedores` VALUES ('CCF911030','Coca-Cola','Esteban','Cruz',5555999911,'Jueves','Jueves','Transferencia','Ignacio Zaragoza',885,8500,'Agricola Oriental','Iztacalco','CDMX'),('CPC650101','Sabritas,Gamesa,Pepsi','Enrique','Marin',5555999922,'Jueves','Viernes','Efectivo','Porfirio Díaz',16,57460,'Juarez Pantitlanl','Nezahualcoyotl','Edo. México'),('GBI600203','Bimbo','Juan','Alcazar',5555999999,'Lunes','Martes','Efectivo',NULL,NULL,NULL,NULL,NULL,NULL),('PPV894562','Barcel','Bruno','Tellez',5611256412,'Miercoles','Viernes','Efectivo',NULL,NULL,NULL,NULL,NULL,NULL),('TEP961122','Cooperativa Pascual','Jorge','Juarez',5566771111,'Lunes','Lunes','Trasnferencia','Recreo',156,8620,'Barrio de los reyes','Iztacalco','CDMX');
/*!40000 ALTER TABLE `proveedores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `v_ventasxemp`
--

DROP TABLE IF EXISTS `v_ventasxemp`;
/*!50001 DROP VIEW IF EXISTS `v_ventasxemp`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `v_ventasxemp` AS SELECT 
 1 AS `Numero de seguridad social`,
 1 AS `Nombre Completo`,
 1 AS `NumVentas`,
 1 AS `Monto`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `ventas`
--

DROP TABLE IF EXISTS `ventas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ventas` (
  `NumV` int NOT NULL,
  `Fecha` date DEFAULT NULL,
  `Hora` time DEFAULT NULL,
  `Subtotal` decimal(7,2) DEFAULT NULL,
  `IVA` decimal(7,2) DEFAULT NULL,
  `Total` decimal(7,2) DEFAULT NULL,
  `Clientes_RFC` varchar(13) DEFAULT NULL,
  `Personal_NumSS` int NOT NULL,
  PRIMARY KEY (`NumV`),
  KEY `Clientes_RFC` (`Clientes_RFC`),
  KEY `Personal_NumSS` (`Personal_NumSS`),
  CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`Clientes_RFC`) REFERENCES `clientes` (`RFC`),
  CONSTRAINT `ventas_ibfk_2` FOREIGN KEY (`Personal_NumSS`) REFERENCES `personal` (`NumSS`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ventas`
--

LOCK TABLES `ventas` WRITE;
/*!40000 ALTER TABLE `ventas` DISABLE KEYS */;
INSERT INTO `ventas` VALUES (1,'2022-11-07','09:00:00',98.28,15.72,114.00,'CARH810911',321),(2,'2022-11-07','09:05:00',73.28,11.72,85.00,'DOME751202',321),(3,'2022-07-11','09:10:00',43.10,6.90,50.00,'CARH810911',456),(4,'2023-01-17','09:21:00',159.48,25.52,185.00,NULL,456);
/*!40000 ALTER TABLE `ventas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'compraventa'
--

--
-- Dumping routines for database 'compraventa'
--

--
-- Final view structure for view `prodsmasvendidos`
--

/*!50001 DROP VIEW IF EXISTS `prodsmasvendidos`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `prodsmasvendidos` AS select `p`.`CodProd` AS `CodProd`,`p`.`DescripC` AS `DescripC`,`pv`.`PrecioV` AS `PrecioV`,sum(`pv`.`Cantidad`) AS `Total_Prod` from (`productos` `p` join `productosv` `pv` on((`p`.`CodProd` = `pv`.`Productos_CodProd`))) group by `p`.`CodProd`,`p`.`DescripC`,`pv`.`PrecioV` having (`Total_Prod` > 2) order by `Total_Prod` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `v_ventasxemp`
--

/*!50001 DROP VIEW IF EXISTS `v_ventasxemp`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `v_ventasxemp` AS select `p`.`NumSS` AS `Numero de seguridad social`,concat(`p`.`Nombre`,'',`p`.`ApePaterno`,' ',`p`.`ApeMaterno`) AS `Nombre Completo`,count(`v`.`NumV`) AS `NumVentas`,sum(`v`.`Total`) AS `Monto` from (`personal` `p` left join `ventas` `v` on((`p`.`NumSS` = `v`.`Personal_NumSS`))) group by `p`.`NumSS`,`p`.`Nombre`,`p`.`ApePaterno`,`p`.`ApeMaterno` order by `p`.`NumSS` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-25 20:46:07
