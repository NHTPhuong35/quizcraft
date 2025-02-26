-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: localhost    Database: tracnghiem
-- ------------------------------------------------------
-- Server version	8.0.36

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
-- Table structure for table `answers`
--

DROP TABLE IF EXISTS `answers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `answers` (
  `awID` int NOT NULL AUTO_INCREMENT,
  `qID` int NOT NULL,
  `awContent` text,
  `awPictures` text,
  `isRight` tinyint DEFAULT NULL,
  `awStatus` tinyint DEFAULT NULL,
  PRIMARY KEY (`awID`),
  KEY `qID` (`qID`),
  CONSTRAINT `answers_ibfk_1` FOREIGN KEY (`qID`) REFERENCES `questions` (`qID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `answers`
--

LOCK TABLES `answers` WRITE;
/*!40000 ALTER TABLE `answers` DISABLE KEYS */;
INSERT INTO `answers` VALUES (1,1,'3',NULL,0,1),(2,1,'4',NULL,1,1),(3,1,'5',NULL,0,1),(4,2,'1',NULL,0,1),(5,2,'2',NULL,1,1),(6,3,'Christopher Columbus',NULL,1,1),(7,3,'Marco Polo',NULL,0,1);
/*!40000 ALTER TABLE `answers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exams`
--

DROP TABLE IF EXISTS `exams`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `exams` (
  `testCode` varchar(20) NOT NULL,
  `exOrder` varchar(1) NOT NULL,
  `exCode` varchar(20) NOT NULL,
  `ex_quesIDs` text,
  PRIMARY KEY (`testCode`,`exOrder`),
  UNIQUE KEY `exCode` (`exCode`),
  CONSTRAINT `exams_ibfk_1` FOREIGN KEY (`testCode`) REFERENCES `test` (`testCode`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exams`
--

LOCK TABLES `exams` WRITE;
/*!40000 ALTER TABLE `exams` DISABLE KEYS */;
INSERT INTO `exams` VALUES ('4_5,7,8,34,37','A','4_5,7,8,34,37A',''),('4_5,7,8,34,37','B','4_5,7,8,34,37B',''),('EX001','A','EX001A','1,2'),('EX001','B','EX001B','2,1'),('EX002','A','EX002A','3');
/*!40000 ALTER TABLE `exams` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `logs`
--

DROP TABLE IF EXISTS `logs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `logs` (
  `logID` int NOT NULL,
  `logContent` text,
  `logUserID` int NOT NULL,
  `logExCode` varchar(20) NOT NULL,
  `logDate` datetime DEFAULT NULL,
  PRIMARY KEY (`logID`),
  KEY `logUserID` (`logUserID`),
  KEY `logExCode` (`logExCode`),
  CONSTRAINT `logs_ibfk_1` FOREIGN KEY (`logUserID`) REFERENCES `users` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `logs_ibfk_2` FOREIGN KEY (`logExCode`) REFERENCES `exams` (`exCode`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `logs`
--

LOCK TABLES `logs` WRITE;
/*!40000 ALTER TABLE `logs` DISABLE KEYS */;
INSERT INTO `logs` VALUES (1,'Học sinh làm bài kiểm tra EX002',1,'EX001A','2025-02-19 18:25:56'),(2,'Giáo viên tạo bài kiểm tra EX001',2,'EX001A','2025-02-19 18:25:56'),(3,'Học sinh làm bài kiểm tra EX002',3,'EX002A','2025-02-19 18:25:56');
/*!40000 ALTER TABLE `logs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `questions`
--

DROP TABLE IF EXISTS `questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questions` (
  `qID` int NOT NULL AUTO_INCREMENT,
  `qContent` text,
  `qPictures` text,
  `qTopicID` int NOT NULL,
  `qLevel` varchar(10) DEFAULT NULL,
  `qStatus` tinyint DEFAULT NULL,
  PRIMARY KEY (`qID`),
  KEY `qTopicID` (`qTopicID`),
  CONSTRAINT `questions_ibfk_1` FOREIGN KEY (`qTopicID`) REFERENCES `topics` (`tpID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `questions`
--

LOCK TABLES `questions` WRITE;
/*!40000 ALTER TABLE `questions` DISABLE KEYS */;
INSERT INTO `questions` VALUES (1,'2 + 2 bằng bao nhiêu?',NULL,14,'Dễ',1),(2,'Số nguyên tố nhỏ nhất là gì?',NULL,14,'Trung bình',1),(3,'Ai là người phát hiện ra châu Mỹ?',NULL,22,'Khó',1),(24,'Phương trình bậc hai có bao nhiêu nghiệm thực?',NULL,17,'Easy',1),(25,'Định lý Pythagoras áp dụng cho loại tam giác nào?','pythagoras.jpg',13,'Medium',1),(26,'Số nguyên tố nhỏ nhất là số nào?',NULL,13,'Easy',1),(27,'Vận tốc ánh sáng trong chân không xấp xỉ bao nhiêu km/s?','light_speed.jpg',23,'Hard',1),(33,'Đơn vị đo cường độ dòng điện là gì?',NULL,23,'Easy',1),(34,'Chiến tranh thế giới thứ hai kết thúc vào năm nào?','ww2.jpg',4,'Medium',1),(35,'Ai là người lãnh đạo cuộc khởi nghĩa Hai Bà Trưng?',NULL,4,'Easy',1),(42,'Sông nào dài nhất Việt Nam?',NULL,22,'Medium',1),(43,'Thủ đô của Nhật Bản là thành phố nào?',NULL,22,'Easy',1),(44,'Nguyên tố phổ biến nhất trong vũ trụ là gì?',NULL,19,'Hard',1),(45,'Lực hấp dẫn được nhà khoa học nào phát hiện?','gravity.jpg',23,'Medium',1),(46,'Châu lục nào có diện tích lớn nhất thế giới?',NULL,22,'Easy',1),(47,'Trong Tam Quốc Diễn Nghĩa, ai là người kết nghĩa huynh đệ với Quan Vũ và Trương Phi?',NULL,24,'Medium',1);
/*!40000 ALTER TABLE `questions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `result`
--

DROP TABLE IF EXISTS `result`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `result` (
  `rs_num` tinyint NOT NULL,
  `userID` int NOT NULL,
  `exCode` varchar(20) NOT NULL,
  `rs_anwsers` longtext,
  `rs_mark` decimal(10,0) DEFAULT NULL,
  `rs_date` datetime DEFAULT NULL,
  PRIMARY KEY (`rs_num`,`userID`,`exCode`),
  KEY `exCode` (`exCode`),
  KEY `userID` (`userID`),
  CONSTRAINT `result_ibfk_1` FOREIGN KEY (`exCode`) REFERENCES `exams` (`exCode`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `result_ibfk_2` FOREIGN KEY (`userID`) REFERENCES `users` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `result`
--

LOCK TABLES `result` WRITE;
/*!40000 ALTER TABLE `result` DISABLE KEYS */;
INSERT INTO `result` VALUES (1,3,'EX001A','2,1',8,'2025-02-19 18:26:08'),(2,3,'EX002A','6',7,'2025-02-19 18:26:08'),(3,3,'EX001A','2,1',10,'2025-02-19 22:56:08');
/*!40000 ALTER TABLE `result` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `test`
--

DROP TABLE IF EXISTS `test`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `test` (
  `testID` int NOT NULL,
  `testCode` varchar(20) NOT NULL,
  `testTitle` text,
  `testTime` int DEFAULT NULL,
  `tpID` int NOT NULL,
  `num_easy` int DEFAULT NULL,
  `num_medium` int DEFAULT NULL,
  `num_diff` int DEFAULT NULL,
  `testLimit` tinyint DEFAULT NULL,
  `testDate` date DEFAULT NULL,
  `testStatus` int DEFAULT NULL,
  PRIMARY KEY (`testID`,`tpID`),
  UNIQUE KEY `testCode_UNIQUE` (`testCode`),
  KEY `tpID` (`tpID`),
  CONSTRAINT `test_ibfk_1` FOREIGN KEY (`tpID`) REFERENCES `topics` (`tpID`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `test`
--

LOCK TABLES `test` WRITE;
/*!40000 ALTER TABLE `test` DISABLE KEYS */;
INSERT INTO `test` VALUES (1,'EX001','Bài kiểm tra Toán 1',30,1,2,1,1,1,'2024-02-19',1),(2,'EX002','Bài kiểm tra Lịch sử',45,2,1,1,1,1,'2024-02-19',1),(3,'31','Bài kiểm tra Văn học',20,1,3,4,2,2,'2025-02-19',1),(4,'4_5,7,8,34,37','kiểm tra cuối kì',20,5,7,6,2,2,'2025-02-25',2);
/*!40000 ALTER TABLE `test` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `topics`
--

DROP TABLE IF EXISTS `topics`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `topics` (
  `tpID` int NOT NULL AUTO_INCREMENT,
  `tpTitle` text,
  `tpParent` int DEFAULT NULL,
  `tpStatus` tinyint DEFAULT NULL,
  PRIMARY KEY (`tpID`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `topics`
--

LOCK TABLES `topics` WRITE;
/*!40000 ALTER TABLE `topics` DISABLE KEYS */;
INSERT INTO `topics` VALUES (1,'Toán học',0,1),(2,'Lịch sử',0,1),(4,'Chiến tranh thế giới',2,1),(5,'Tin học',0,1),(6,'Văn học',0,1),(7,'Excel',5,1),(8,'Word',5,1),(9,'Hiện đại',6,1),(10,'Trung đại',6,1),(11,'Lớp 10',1,1),(13,'Hàm số',11,1),(14,'Chương 1',13,1),(16,'Hóa học',0,1),(17,'Chương 2',13,1),(18,'Khoa học',0,1),(19,'Thiên văn',18,1),(21,'Kinh tế học',0,1),(22,'Địa lí',0,1),(23,'Vật lí',0,1),(24,'Tam quốc diễn nghĩa',6,1);
/*!40000 ALTER TABLE `topics` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `userID` int NOT NULL AUTO_INCREMENT,
  `userName` varchar(40) DEFAULT NULL,
  `userEmail` varchar(255) NOT NULL,
  `userPassword` varchar(64) DEFAULT NULL,
  `userFullName` varchar(40) DEFAULT NULL,
  `isAdmin` tinyint DEFAULT NULL,
  PRIMARY KEY (`userID`),
  UNIQUE KEY `userEmail` (`userEmail`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'Oanh','hoichima@gmail.com','3f4284ad84767d103a07b0496b807d8d577ad06db1e9d4f4be3dafa6d2c8c389','Lee Oanh',1),(2,'Goldner','King11@hotmail.com','abc123','Kathryne Goldner',0),(3,'Bechtelar','Hans0@yahoo.com','abc123','Rosina Bechtelar',0),(4,'Baumbach','Stephanie.Kautzer@gmail.com','abc123','Nicholaus Baumbach',0),(5,'Herman','Joshua.Fisher51@hotmail.com','abc123','Eveline Herman',0),(6,'Kuhic','Lane.Schowalter72@hotmail.com','abc123','Abigail Kuhic',0),(7,'admin','admin@example.com','admin123','Administrator',1),(8,'teacher1','teacher1@example.com','teach123','Giáo viên 1',0),(9,'student1','student1@example.com','stu123','Học sinh 1',0),(10,'Ẩn danh','lasaoma@gmail.com','3f4284ad84767d103a07b0496b807d8d577ad06db1e9d4f4be3dafa6d2c8c389','Ẩn danh',0),(13,'Oanh','hoichima1@gmail.com','f15c8bdb2b76a4885987c2c13804bfaee5f22e052ce40a7b052d836fed754507','Lê Oanh',1);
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

-- Dump completed on 2025-02-26 12:31:45
