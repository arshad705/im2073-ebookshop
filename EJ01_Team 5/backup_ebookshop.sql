-- MySQL dump 10.13  Distrib 9.2.0, for Win64 (x86_64)
--
-- Host: localhost    Database: ebookshop
-- ------------------------------------------------------
-- Server version	9.2.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `ebookshop`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `ebookshop` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `ebookshop`;

--
-- Table structure for table `books`
--

DROP TABLE IF EXISTS `books`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `books` (
  `id` int NOT NULL,
  `title` varchar(50) DEFAULT NULL,
  `author` varchar(50) DEFAULT NULL,
  `price` float DEFAULT NULL,
  `qty` int DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `category` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `books`
--

LOCK TABLES `books` WRITE;
/*!40000 ALTER TABLE `books` DISABLE KEYS */;
INSERT INTO `books` VALUES (1001,'Grimm\'s Fairy Tales','Jacob and Wilhelm Grimm',12.99,500,'http://localhost:9999/ebookshop/bookcovers/book1.png','children'),(1002,'The Complete Fairy Tales of Charles Perrault','Charles Perrault',15.49,500,'http://localhost:9999/ebookshop/bookcovers/book2.png','children'),(1003,'The Fairy Tales of the Brothers Grimm','Brothers Grimm (translated by Ellen Frank)',10.99,498,'http://localhost:9999/ebookshop/bookcovers/book3.png','children'),(1004,'The Blue Fairy Book','Andrew Lang',18.99,499,'http://localhost:9999/ebookshop/bookcovers/book4.png','children'),(1005,'The Arabian Nights','Anonymous',22.99,500,'http://localhost:9999/ebookshop/bookcovers/book5.png','children'),(1006,'The Godfather','Mario Puzo',25.99,500,'http://localhost:9999/ebookshop/bookcovers/book6.png','movie'),(1007,'Gone with the Wind','Margaret Mitchell',19.99,500,'http://localhost:9999/ebookshop/bookcovers/book7.png','movie'),(1008,'The Lord of the Rings','J.R.R. Tolkien',24.99,500,'http://localhost:9999/ebookshop/bookcovers/book8.png','movie'),(1009,'To Kill a Mockingbird','Harper Lee',14.99,500,'http://localhost:9999/ebookshop/bookcovers/book9.png','movie'),(1010,'1984','George Orwell',9.99,500,'http://localhost:9999/ebookshop/bookcovers/book10.png','movie');
/*!40000 ALTER TABLE `books` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cart_records`
--

DROP TABLE IF EXISTS `cart_records`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart_records` (
  `id` int NOT NULL,
  `title` varchar(50) DEFAULT NULL,
  `author` varchar(50) DEFAULT NULL,
  `price` float DEFAULT NULL,
  `qty` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart_records`
--

LOCK TABLES `cart_records` WRITE;
/*!40000 ALTER TABLE `cart_records` DISABLE KEYS */;
INSERT INTO `cart_records` VALUES (1001,'Java for dummies','Tan Ah Teck',11.11,11);
/*!40000 ALTER TABLE `cart_records` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_records`
--

DROP TABLE IF EXISTS `order_records`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_records` (
  `order_id` varchar(255) NOT NULL,
  `id` varchar(255) NOT NULL,
  `qty_ordered` int NOT NULL,
  `cust_name` varchar(255) DEFAULT NULL,
  `cust_email` varchar(255) DEFAULT NULL,
  `cust_phone` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_records`
--

LOCK TABLES `order_records` WRITE;
/*!40000 ALTER TABLE `order_records` DISABLE KEYS */;
INSERT INTO `order_records` VALUES ('09350222-7be0-4cd8-98ab-d58a5e69abdb','1005',1,'1','1@gmail.com','12345678'),('3cccb89f-a4ad-455f-92b0-083a9de49319','1003',1,'1','1@gmail.com','12345678'),('413d25e8-e4ac-4c51-b090-5b2a3110120c','1007',1,'1','1@gmail.com','12345678'),('48b4baef-c9eb-42c7-8c96-1c1c26739a03','1004',9999,'1','1@gmail.com','12345678'),('497438ac-fe9c-4235-bb93-09daef2c25d8','1004',1,'1','1@gmail.com','12345678'),('5840d43d-e53b-4047-b887-d7f8fe2480c8','1005',1,'dfd','1@gmail.com','86879567'),('83069d9a-dcf8-4bb3-b96a-507f4d175437','1004',1,'1','1@gmail.com','12345678'),('97958481-2c50-4d65-9959-cd121d28357b','1003',1,'2','2@','87654321'),('9cfb6758-94ae-47a5-95a6-b667bab53719','1004',1,'a','a@a','11111111'),('a408a071-ce4a-4419-a93a-1950a017b664','1005',2,'1','1@gmail.com','12345678'),('a4cbfa1f-0e30-4e9e-9fb3-56ee41743954','1009',1,'dfd','1@gmail.com','86879567'),('b0ecbe91-14d6-4817-8a85-4db315014f95','1005',1,'1','1@gmail.com','12345678'),('b45b93b5-e08e-4f60-9a74-36ce8d68b6c4','1003',1,'1','@','12345678'),('becce7a9-1f5e-46ec-914c-573db63a7fd7','1001',1,'1','1@gmail.com','12345678'),('bf9f9be6-d09c-46d0-a28c-b735fdd00273','1007',1,'1','1@gmail.com','12345678'),('c613324c-ca81-4d56-82e7-e68fb0260e0f','1003',2,'eeee','1@gmail.com','12345678'),('cc3a9f7e-91bf-4f07-a33f-feb0247efa2a','1003',1,'dfd','1@gmail.com','86879567'),('e6ff62f8-3d2c-43c9-ae8e-7626b976040b','1005',1,'1','1@gmail.com','12345678'),('ee53b3a8-7bc9-4a3e-ba6a-9ba357f4eb5c','1005',1,'1','1@gmail.com','12345678'),('f54789de-58d7-46bd-b768-fa1459e6b6ad','1006',1,'1','1@gmail.com','12345678');
/*!40000 ALTER TABLE `order_records` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'1','1'),(2,'www','www');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-03-19 13:05:07
